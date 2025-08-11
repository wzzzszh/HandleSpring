package org.simpleframework.aop;

import org.simpleframework.aop.annotation.Aspect;
import org.simpleframework.aop.annotation.Order;
import org.simpleframework.aop.aspect.AspectInfo;
import org.simpleframework.aop.aspect.DefaultAspect;
import org.simpleframework.core.BeanContainer;
import org.simpleframework.util.ValidationUtil;

import java.lang.annotation.Annotation;
import java.net.Proxy;
import java.util.*;

public class AspectWeaver {
    private BeanContainer beanContainer;
    public AspectWeaver() {
        this.beanContainer = BeanContainer.getInstance();
    }
    public void doAop() {

        //1.获取所有的切面类
        Set<Class<?>> aspectSet = beanContainer.getClassesByAnnotation(Aspect.class);
//        //2.将切面类按照不同的织入目标进行切分
//        Map<Class<? extends Annotation>, List<AspectInfo>> categorizedMap = new HashMap<Class<? extends Annotation>, List<AspectInfo>>();
//        if(ValidationUtil.isEmpty(aspectSet))return;
//        for (Class<?> aspectClass : aspectSet) {
//            if(verifyAspect(aspectClass)) {
//                categorizeAspect(categorizedMap,aspectClass);
//            }else {
//                throw new RuntimeException("Aspect class must be annotated with @Aspect and @Order," +
//                        "and must extend from DefaultAspect.class or Aspect.class value is Aspect.class");
//            }
//        }
//        //3.按照不同的织入目标分别去按序织入Aspect的逻辑
//        if(ValidationUtil.isEmpty(categorizedMap))return;
//        for(Class<? extends Annotation> category : categorizedMap.keySet()) {
//            weaveByCategory(category,categorizedMap.get(category));
//        }
        //2.拼装AspectInfoList
        if(ValidationUtil.isEmpty(aspectSet)) {
            return;
        }
        //2.封装@Aspect标记的类为AspectInfoList
        List<AspectInfo> aspectInfoList = packAspectInfoList(aspectSet);
        //3.遍历容器里的类
        Set<Class<?>> classSet = beanContainer.getClasses();
        for(Class<?> targetClass : classSet) {
            if(targetClass.isAnnotationPresent(Aspect.class)) {
                continue;
            }
            //4.粗筛符合条件的Aspect,获取粗筛之后的AspectList
           List<AspectInfo> roughMatchedAspectList =
                   collectRoughMatchedAspectListForSpecificClass(aspectInfoList,targetClass);
            //5.尝试进行Aspect的织入
            wrapIfNecessary(roughMatchedAspectList,targetClass);
        }


    }

    private void wrapIfNecessary(List<AspectInfo> roughMatchedAspectList, Class<?> targetClass) {
        if(ValidationUtil.isEmpty(roughMatchedAspectList)) {
            return;
        }
        //创建动态代理对象
        AspectListExecutor aspectListExecutor = new AspectListExecutor(targetClass, roughMatchedAspectList);
        Object proxyBean = proxyCreator.createProxy(targetClass, aspectListExecutor);
        beanContainer.addBean(targetClass, proxyBean);
    }

    private List<AspectInfo> collectRoughMatchedAspectListForSpecificClass(List<AspectInfo> aspectInfoList, Class<?> targetClass) {
        List<AspectInfo> roughMatchedAspectList = new ArrayList<>();
        for(AspectInfo aspectInfo : aspectInfoList) {
            //1.判断是否符合Aspect的表达式，目前阶段主要是校验within
            if(aspectInfo.getPointcutLocator().roughMatches(targetClass)) {
                roughMatchedAspectList.add(aspectInfo);
            }
        }
        return roughMatchedAspectList;

    }

    private List<AspectInfo> packAspectInfoList(Set<Class<?>> aspectSet) {
        List<AspectInfo> aspectInfoList = new ArrayList<>();
        for(Class<?> aspectClass : aspectSet) {
            //校验Aspect类是否符合规范
            if(verifyAspect(aspectClass)){
                Order orderTag = aspectClass.getAnnotation(Order.class);
                Aspect aspectTag=aspectClass.getAnnotation(Aspect.class);
                DefaultAspect defaultAspect=(DefaultAspect)beanContainer.getBean(aspectClass);
                //初始化表达式定位器
                PointcutLocator pointcutLocator = new PointcutLocator(aspectTag.pointcut());
                AspectInfo aspectInfo =new AspectInfo(orderTag.value(), defaultAspect,pointcutLocator);
                aspectInfoList.add(aspectInfo);
            }else{
                throw new RuntimeException(aspectClass.getName()+" is not annotated with @Aspect and @Order annotation");
            }
        }
        return aspectInfoList;
    }
//
//    private void weaveByCategory(Class<? extends Annotation> category, List<AspectInfo> aspectInfoList) {
//        //1.获取被代理类集合
//        Set<Class<?>> classSet = beanContainer.getClassesByAnnotation(category);
//        //2.配置代理类
//        if(ValidationUtil.isEmpty(classSet))return;
//        for (Class<?> targetClass : classSet) {
//            AspectListExecutor aspectListExecutor = new AspectListExecutor(targetClass,aspectInfoList);
//            Object proxyBean = proxyCreator.createProxy(targetClass, aspectListExecutor);
//            //3.将代理类替换到BeanContainer中
////            beanContainer.removeBean(targetClass);
//            beanContainer.addBean(targetClass,proxyBean);
//        }
//
//
//
//    }
//
//    //2.将切面类按照不同的织入目标进行切分
//    private void categorizeAspect(Map<Class<? extends Annotation>, List<AspectInfo>> categorizedMap, Class<?> aspectClass) {
//        Order orderTag = aspectClass.getAnnotation(Order.class);
//        int orderIndex = orderTag.value();
//        Aspect aspectTag = aspectClass.getAnnotation(Aspect.class);
//        Class<? extends Annotation> target = aspectTag.value();
//        DefaultAspect aspect = (DefaultAspect) beanContainer.getBean(aspectClass);
//        if(!categorizedMap.containsKey(target)) {
//            List<AspectInfo> aspectInfoList = new ArrayList<>();
//            aspectInfoList.add(new AspectInfo(orderIndex,aspect));
//            categorizedMap.put(target,aspectInfoList);
//        }else {
//            categorizedMap.get(target).add(new AspectInfo(orderIndex,aspect));
//        }
//
//    }

    //框架中一定要遵守给Aspect类添加@Aspect和@Order标签的规范，同时，必须继承自DefaultAspect.class
    //此外，@Aspect的属性值不能是它本身
    private boolean verifyAspect(Class<?> aspectClass){
        return aspectClass.isAnnotationPresent(Aspect.class)
                && aspectClass.isAnnotationPresent(Order.class)
                && aspectClass.getSuperclass().equals(DefaultAspect.class);

    }
}
