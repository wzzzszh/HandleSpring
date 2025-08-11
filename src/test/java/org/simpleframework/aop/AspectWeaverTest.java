package org.simpleframework.aop;

import com.szh.controller.frontend.MainPageController;
import com.szh.controller.superadmin.HeadLineOperationController;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.simpleframework.core.BeanContainer;
import org.simpleframework.inject.DependencyInjector;

public class AspectWeaverTest {
    @Test
    @DisplayName("AOP测试")
    public void doAopTest() {
        //1.初始化Bean容器
        BeanContainer  beanContainer = BeanContainer.getInstance();
        beanContainer.loadBeans("com.szh");
        if(!beanContainer.isLoaded()){
            return;
        }
        //2.初始化AspectWeaver
        AspectWeaver aspectWeaver = new AspectWeaver();
        aspectWeaver.doAop();
        new DependencyInjector().doIoc();
        //3.获取Controller实例
        HeadLineOperationController headLineOperationController = (HeadLineOperationController) beanContainer.getBean(HeadLineOperationController.class);
//        headLineOperationController.addHeadLine();
//        MainPageController mainPageController = (MainPageController) beanContainer.getBean(MainPageController.class);
//        mainPageController.getMainPageInfo(null,null);
//        headLineOperationController.updateHeadLine(null,null);
        MainPageController mainPageController = (MainPageController) beanContainer.getBean(MainPageController.class);
        mainPageController.getMainPageInfo();

    }
}
