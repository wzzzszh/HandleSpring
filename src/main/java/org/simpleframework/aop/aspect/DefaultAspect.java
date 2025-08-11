package org.simpleframework.aop.aspect;

import org.simpleframework.aop.annotation.Aspect;

import java.lang.reflect.Method;

public abstract class DefaultAspect  {
    /**
     * 事前拦截
     * @param targetClass 被代理的目标类
     * @param method 被代理的目标方法
     * @param args 被代理的目标方法对应的参数列表
     * @throws Throwable
     */
    public void before(Class<?> targetClass, Method method, Object[] args) throws Throwable {
    }

    /**
     * 事后拦截
     * @param targetClass 被代理的目标类
     * @param method 被代理的目标方法
     * @param args 被代理的目标方法对应的参数列表
     * @param returnValue 被代理的目标方法的返回值
     * @throws Throwable
     */
    public Object afterReturning(Class<?> targetClass, Method method,
                                 Object[] args, Object returnValue) throws Throwable {
        return returnValue;
    }

    /**
     * 异常拦截
     * @param targetClass 被代理的目标类
     * @param method 被代理的目标方法
     * @param args 被代理的目标方法对应的参数列表
     * @param e 异常
     * @throws Throwable
     */
    public void afterThrowing(Class<?> targetClass, Method method,
                              Object[] args, Throwable e) throws Throwable {
    }

}
