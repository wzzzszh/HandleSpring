package com.szh.aspect;

import lombok.extern.slf4j.Slf4j;
import org.simpleframework.aop.annotation.Aspect;
import org.simpleframework.aop.annotation.Order;
import org.simpleframework.aop.aspect.DefaultAspect;

import java.lang.reflect.Method;
@Slf4j
@Aspect(pointcut = "execution(* com.szh.controller.frontend..*.*(..))")
//@Aspect(pointcut = "within(com.szh.controller.superadmin.*)")
@Order(value = 2)
public class ControllerInfoRecordAspect extends DefaultAspect {
    @Override
    public void before(Class<?> targetClass, Method method, Object[] args) throws Throwable {
        log.info("开始记录，执行的类是[{}],执行的方法是[{}],参数是[{}]"
                ,targetClass.getName(),method.getName(),args);
    }

    @Override
    public Object afterReturning(Class<?> targetClass, Method method, Object[] args, Object result) throws Throwable {
        log.info("结束记录，执行的类是[{}],执行的方法是[{}],参数是[{}],返回值是[{}]"
                ,targetClass.getName(),method.getName(),args,result);
        return result;
    }

    @Override
    public void afterThrowing(Class<?> targetClass, Method method, Object[] args, Throwable throwable) throws Throwable {
        log.info("异常记录，执行的类是[{}],执行的方法是[{}],参数是[{}],异常是[{}]"
                ,targetClass.getName(),method.getName(),args,throwable);
    }
}
