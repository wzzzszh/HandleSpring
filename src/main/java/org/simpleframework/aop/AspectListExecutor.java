package org.simpleframework.aop;

import lombok.Getter;
import net.sf.cglib.proxy.MethodInterceptor;
import net.sf.cglib.proxy.MethodProxy;
import org.simpleframework.aop.annotation.Aspect;
import org.simpleframework.aop.aspect.AspectInfo;
import org.simpleframework.util.ValidationUtil;

import java.lang.reflect.Method;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/**
 * 切面执行器（创建cglib动态代理时候的参数）
 *
 * 1.按照orderIndex排序
 * 2.执行Before方法
 * 3.执行目标方法
 * 4.执行AfterReturning方法
 * 5.执行AfterThrowing方法
 *
 */
public class AspectListExecutor implements MethodInterceptor {
    //被代理的类
    private Class<?> targetClass;
    //被排序好的Aspect列表
    @Getter
    private List<AspectInfo> sortedAspectInfoList;

    public AspectListExecutor(Class<?> targetClass, List<AspectInfo> aspectInfoList) {
        this.targetClass = targetClass;
        this.sortedAspectInfoList = sortAspectInfoList(aspectInfoList);
    }
    /**
     * 按照orderIndex排序
     * @param aspectInfoList
     * @return
     */
    private List<AspectInfo> sortAspectInfoList(List<AspectInfo> aspectInfoList) {
        Collections.sort(aspectInfoList,new Comparator<AspectInfo>() {
            @Override
            public int compare(AspectInfo o1, AspectInfo o2) {
                return o1.getOrderIndex() - o2.getOrderIndex();
            }
        });
        return aspectInfoList;
    }

    @Override
    public Object intercept(Object proxy, Method method, Object[] args, MethodProxy methodProxy) throws Throwable {
        Object returnValue = null;
        //0.精准筛选所有匹配的AspectInfo
        collectAccurateMatchedAspectInfoList(method);
        if(ValidationUtil.isEmpty((sortedAspectInfoList))){
            //由于调用controller层的会有代理，然后controller层肯定会递归调用
            //Service层，cglib会给Service层也弄一个代理，这时候精准筛选之后
            //肯定会为空，所以直接调用methodProxy.invokeSuper(proxy, args);
            return methodProxy.invokeSuper(proxy, args);
        }
        //1.首先按照升序的顺序，执行完毕所有的Before方法
        invokeBeforeServices(method, args);
        try {
            //2.执行目标方法
            returnValue = methodProxy.invokeSuper(proxy, args);
            //3.如果有返回值那么就，按照降序的方式，执行AfterReturning
            returnValue =  invokeAfterReturningServices(method, args, returnValue);
        } catch (Exception e) {
            //4.如果有异常，那么就按照降序的方式，执行AfterThrowing
            invokeAfterThrowingServices( method, args, e);
            throw new RuntimeException(e);
        }


        return returnValue;
    }

    /**
     * 精准筛选所有匹配的AspectInfo
     * @param method
     */
    private void collectAccurateMatchedAspectInfoList(Method method) {
        if(ValidationUtil.isEmpty(sortedAspectInfoList)){return;}
        Iterator iterator = sortedAspectInfoList.iterator();
        while(iterator.hasNext()){
            AspectInfo aspectInfo = (AspectInfo) iterator.next();
            if(!aspectInfo.getPointcutLocator().accurateMatches(method)){
                iterator.remove();
            }
        }
    }

    private void invokeAfterThrowingServices(Method method, Object[] args, Exception e) throws Throwable {
        List<AspectInfo> newSortedAspectInfoList = this.sortedAspectInfoList;
        Collections.reverse(newSortedAspectInfoList);
        for (AspectInfo aspectInfo : newSortedAspectInfoList) {
            aspectInfo.getAspectObject().afterThrowing(targetClass,method,args,e);
        }
    }

    private Object invokeAfterReturningServices(Method method, Object[] args, Object returnValue) throws Throwable {
        Object result = null;
        List<AspectInfo> newSortedAspectInfoList = this.sortedAspectInfoList;
        Collections.reverse(newSortedAspectInfoList);
        for (AspectInfo aspectInfo : newSortedAspectInfoList) {
            result = aspectInfo.getAspectObject().afterReturning(targetClass, method, args, returnValue);
        }
        return result;
    }


    private void invokeBeforeServices(Method method, Object[] args) throws Throwable {
        for (AspectInfo aspectInfo : sortedAspectInfoList) {
            aspectInfo.getAspectObject().before(targetClass,method,args);
        }
    }
}
