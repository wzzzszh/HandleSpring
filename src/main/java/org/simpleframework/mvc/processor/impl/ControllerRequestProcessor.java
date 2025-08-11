package org.simpleframework.mvc.processor.impl;

import lombok.extern.slf4j.Slf4j;
import org.simpleframework.core.BeanContainer;
import org.simpleframework.core.annotation.Controller;
import org.simpleframework.mvc.RequestProcessorChain;
import org.simpleframework.mvc.annotation.RequestMapping;
import org.simpleframework.mvc.annotation.RequestParam;
import org.simpleframework.mvc.annotation.ResponseBody;
import org.simpleframework.mvc.processor.RequestProcessor;
import org.simpleframework.mvc.render.ResultRender;
import org.simpleframework.mvc.render.impl.JsonResultRender;
import org.simpleframework.mvc.render.impl.ResourceNotFoundResultRender;
import org.simpleframework.mvc.render.impl.ViewResultRender;
import org.simpleframework.mvc.type.ControllerMethod;
import org.simpleframework.mvc.type.RequestPathInfo;
import org.simpleframework.util.ConvertUtil;
import org.simpleframework.util.ValidationUtil;

import javax.servlet.http.HttpServletRequest;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Parameter;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

/**
 * 控制器请求处理器
 */
@Slf4j
public class ControllerRequestProcessor implements RequestProcessor {
    //ioc容器
    private BeanContainer beanContainer;
    //请求与controller方法的映射集合
    private Map<RequestPathInfo, ControllerMethod> pathInfoControllerMethodMap =
            new ConcurrentHashMap<RequestPathInfo, ControllerMethod>();

    /**
     * 依靠容器的能力建立起请求路径、请求方法与控制器方法的映射关系
     */
    public ControllerRequestProcessor() {
        this.beanContainer = BeanContainer.getInstance();
        Set<Class<?>> controllerBeans = beanContainer.getClassesByAnnotation(Controller.class);
        if(ValidationUtil.isEmpty(controllerBeans)){
            log.warn("ControllerBeans is empty");
            return;
        }
        initPathInfoControllerMethodMap(controllerBeans);
    }

    private void initPathInfoControllerMethodMap(Set<Class<?>> controllerBeans) {
        //1.遍历所有被@RequestMapping标记的类，获取类上面该注解的属性值作为一级路径
        for (Class<?> clazz : controllerBeans) {
            RequestMapping classRequestMapping = clazz.getAnnotation(RequestMapping.class);
            if (ValidationUtil.isEmpty(classRequestMapping)) {
                continue;
            }
            String classPath = classRequestMapping.value();
            if (!classPath.startsWith("/")) {
                classPath = "/" + classPath;
            }
            //2.遍历类里所有被@RequestMapping标记的方法，获取方法上面该注解的属性值，作为二级路径
            Method[] methods = clazz.getDeclaredMethods();
            if (ValidationUtil.isEmpty(methods)) {
                continue;
            }
            for (Method method : methods) {
                if(method.isAnnotationPresent(RequestMapping.class)){
                    RequestMapping methodRequestMapping = method.getAnnotation(RequestMapping.class);
                    if (ValidationUtil.isEmpty(methodRequestMapping)) {
                        continue;
                    }
                    String methodPath = methodRequestMapping.value();
                    if (!methodPath.startsWith("/")) {
                        methodPath = "/" + methodPath;
                    }
                    String httpPath = classPath + methodPath;
                    //3.解析方法里被@RequestParam标记的参数，
                    //获取该注解的属性值，作为参数名，
                    //获取被标记的参数的数据类型，建立参数名和参数类型的映射Map<String,Class<?>>
                    Parameter[] parameterTypes = method.getParameters();
                    Map<String, Class<?>> methodParams = new ConcurrentHashMap<>();
                    if(!ValidationUtil.isEmpty(parameterTypes)){
                        for (Parameter parameter : parameterTypes) {  // 直接遍历所有参数
                            RequestParam requestParam = parameter.getAnnotation(RequestParam.class);
                            if (requestParam != null) {  // 仅处理有 @RequestParam 注解的参数
                                // 检查 @RequestParam 的 value 是否为空
                                if (ValidationUtil.isEmpty(requestParam.value())) {
                                    throw new IllegalArgumentException("RequestParam annotation value is empty for parameter: " + parameter.getName());
                                }
                                methodParams.put(requestParam.value(), parameter.getType());
                            }
                            // 无 @RequestParam 注解的参数，框架自动处理（如按名称绑定）
                        }
                    }

                    //4.将获取到的信息封装成RequestPathInfo实例和ControllerMethod实例，放置到映射表里
                    //给Value赋值，GET or POST
                    String httpMethod = String.valueOf(methodRequestMapping.method());
                    RequestPathInfo reqPathInfo = new RequestPathInfo(httpPath, httpMethod);
                    if(this.pathInfoControllerMethodMap.containsKey(reqPathInfo)){
                        log.warn("Duplicate request path info: {}", reqPathInfo);
                    }
                    //给Key赋值
                    ControllerMethod controllerMethod = new ControllerMethod(clazz, method, methodParams);
                    //将获取到的信息封装成RequestPathInfo实例和ControllerMethod实例，放置到映射表里
                    pathInfoControllerMethodMap.put(reqPathInfo, controllerMethod);
                }
            }
        }
//                return pathInfoControllerMethodMap;
    }

    @Override
    public boolean process(RequestProcessorChain requestProcessorChain) throws Exception {
        //1.解析HttpSevletRequest的请求方法，请求路径，获取对应的ControllerMethod实例
        String requestPath = requestProcessorChain.getRequestPath();
        String requestMethod = requestProcessorChain.getRequestMethod();
        RequestPathInfo reqPathInfo = new RequestPathInfo(requestPath, requestMethod);
        ControllerMethod controllerMethod = pathInfoControllerMethodMap.get(reqPathInfo);
        if(controllerMethod==null){
            requestProcessorChain.setResultRender(new ResourceNotFoundResultRender(requestMethod,requestPath));
            log.warn("ControllerMethod is empty");
            return false;
        }
        //2.解析请求参数，并传递给获取到的ControllerMethod实例去执行
        Object result = invokeControllerMethod(controllerMethod,requestProcessorChain.getRequest());
        //3.根据处理的结果，选择对应的render进行渲染
        setResultRender(result,controllerMethod,requestProcessorChain);
        return true;
    }

    /**
     * 选择对应的render进行渲染
     * @param result
     * @param controllerMethod
     * @param requestProcessorChain
     */
    private void setResultRender(Object result, ControllerMethod controllerMethod, RequestProcessorChain requestProcessorChain) {
        if(result == null){
            return;
        }
        ResultRender resultRender;
        boolean isJson = controllerMethod.getMethod().isAnnotationPresent(ResponseBody.class);
        if(isJson){
            resultRender = new JsonResultRender(result);
        }else {
            resultRender = new ViewResultRender(result);
        }
        requestProcessorChain.setResultRender(resultRender);
    }

    private Object invokeControllerMethod(ControllerMethod controllerMethod, HttpServletRequest request) {
        //1.从请求里获取GET或者POST的参数名及其对应的值
        Map<String,String> requestParameterMap = new HashMap<String, String>();
        //GET\POST方法的请求参数获取方式
        Map<String,String[]> parameterMap = request.getParameterMap();
        for (Map.Entry<String, String[]> entry : parameterMap.entrySet()) {
            String[] values = entry.getValue();
            if (values.length > 0) {
                requestParameterMap.put(entry.getKey(), values[0]);
            }
        }
        //2.根据获取到的请求参数名及其对应的值，以及controllerMethod里面的参数和类型的映射关系，去实例化出方
        List<Object> methodParams = new ArrayList<>();
        Map<String, Class<?>> methodParamMap = controllerMethod.getMethodParams();
        for (String paramName : methodParamMap.keySet()) {
            Class<?> type = methodParamMap.get(paramName);
            String requestValue = requestParameterMap.get(paramName);
            Object value;
            if(requestValue == null){
                //将请求里的参数值转换为方法参数的类型,只支持基本数据类型还要包装类
                value = ConvertUtil.primitiveNull(type);
            }else{
                value = ConvertUtil.convert(requestValue,type);
            }
            methodParams.add(value);
        }
        //3.执行Controller里面对应的方法并返回结果
        Object controller = beanContainer.getBean(controllerMethod.getControllerClass());
        Method invokeMethod = controllerMethod.getMethod();
        invokeMethod.setAccessible(true);
        Object result = new Object();
        try {
            if(methodParams.size() == 0){
                result = invokeMethod.invoke(controller);
            }
            result = invokeMethod.invoke(controller,methodParams.toArray());
        } catch (IllegalAccessException | InvocationTargetException e) {
            log.error("Invoke method error",e);
        }
        return result;
    }


}
