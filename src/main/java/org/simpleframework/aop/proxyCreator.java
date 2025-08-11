package org.simpleframework.aop;

import net.sf.cglib.proxy.Enhancer;
import net.sf.cglib.proxy.MethodInterceptor;

public class proxyCreator {
    /**
     * 创建动态代理对象并且返回
     * @param target 被代理的对象
     * @param methodInterceptor 方法拦截器
     * @return 代理对象
     */
    public static Object createProxy(Class<?> target, MethodInterceptor methodInterceptor) {
        return Enhancer.create(target, methodInterceptor);
    }
}
