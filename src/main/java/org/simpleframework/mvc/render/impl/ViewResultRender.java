package org.simpleframework.mvc.render.impl;

import org.simpleframework.mvc.RequestProcessorChain;
import org.simpleframework.mvc.render.ResultRender;
import org.simpleframework.mvc.type.ModelAndView;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.Map;

/**
 * 页面视图结果渲染器
 */
public class ViewResultRender implements ResultRender {
    private ModelAndView modelAndView;
    public ViewResultRender(Object result) {
        //1.如果入参类型是ModelAndView，则直接赋值给成员变量
        if(result instanceof ModelAndView){
            this.modelAndView = (ModelAndView) result;
        }
        //2.如果入参类型是String，则为视图，需要包装后才赋值给成员变量
        else if(result instanceof String){
            this.modelAndView = new ModelAndView().setView((String) result);
        }
        //3.针对其他情况，则直接抛出异常
        else{
            throw new IllegalArgumentException("ViewResultRender的入参类型必须是ModelAndView或String");
        }
    }

    @Override
    public void render(RequestProcessorChain requestProcessorChain) throws Exception {
        //1.从requestProcessorChain中获取request和response
        HttpServletRequest request = requestProcessorChain.getRequest();
        HttpServletResponse response = requestProcessorChain.getResponse();
        //2.从modelAndView中获取view和modelMap
        String view = modelAndView.getView();
        Map<String, Object> modelMap = modelAndView.getModelMap();
        //3.将modelMap中的数据放到request中
        modelMap.forEach((key, value) -> {
            request.setAttribute(key, value);
        });
        //4.请求转发到view
        request.getRequestDispatcher("/templates/"+view).forward(request, response);
    }
}
