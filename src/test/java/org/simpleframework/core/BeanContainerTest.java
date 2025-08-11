package org.simpleframework.core;

import org.simpleframework.mvc.DispatcherServlet;
import com.szh.controller.frontend.MainPageController;
import com.szh.service.solo.HeadLineService;
import com.szh.service.solo.impl.HeadLineServiceImpl;
import org.junit.jupiter.api.*;
import org.simpleframework.core.annotation.Controller;
import org.simpleframework.core.annotation.Service;

import java.util.Set;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class BeanContainerTest {
    private static BeanContainer beanContainer;
    @BeforeAll
    static void init(){
        beanContainer = org.simpleframework.core.BeanContainer.getInstance();
    }
    @DisplayName("BeanMap获取方法：loadBeanTest")
    @Order(1)
    @Test
    public void loadBeanTest(){
        Assertions.assertEquals(false,beanContainer.isLoaded());
        beanContainer.loadBeans("com.szh");
        Assertions.assertEquals(6,beanContainer.getBeanMapSize());
        Assertions.assertEquals(true,beanContainer.isLoaded());
    }
    @DisplayName("根据类获取实例：getBeanTest")
    @Order(2)
    @Test
    public void getBeanTest(){
        MainPageController controller = (MainPageController) beanContainer.getBean(MainPageController.class);
        Assertions.assertEquals(true,controller instanceof MainPageController);
        DispatcherServlet dispatcherServlet = (DispatcherServlet) beanContainer.getBean(DispatcherServlet.class);
        Assertions.assertEquals(null,dispatcherServlet);
    }
    @DisplayName("根据注解获取Class集合：getClassesByAnnotaionTest")
    @Order(3)
    @Test
    public void getClassesByAnnotationTest(){
        Assertions.assertEquals(true,beanContainer.isLoaded());
        Set<Class<?>> classesByAnnotation = beanContainer.getClassesByAnnotation(Service.class);
        Assertions.assertEquals(3,classesByAnnotation.size());
        Assertions.assertEquals(3,beanContainer.getClassesByAnnotation(Controller.class).size());
    }
    @Test
    @Order(4)
    @DisplayName("根据接口或者父类来获取集合：getClassesBySuperTest")
    public void getClassesBySuperTest(){
        Assertions.assertEquals(true,beanContainer.isLoaded());
        Set<Class<?>> classesBySuper = beanContainer.getClassesBySuper(HeadLineService.class);
        Assertions.assertEquals(true,classesBySuper.contains(HeadLineServiceImpl.class));
    }
}
