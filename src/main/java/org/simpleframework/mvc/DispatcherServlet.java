package org.simpleframework.mvc;

import com.szh.controller.frontend.MainPageController;
import com.szh.controller.superadmin.HeadLineOperationController;
import lombok.extern.slf4j.Slf4j;
import org.simpleframework.aop.AspectWeaver;
import org.simpleframework.core.BeanContainer;
import org.simpleframework.inject.DependencyInjector;
import org.simpleframework.mvc.processor.RequestProcessor;
import org.simpleframework.mvc.processor.impl.ControllerRequestProcessor;
import org.simpleframework.mvc.processor.impl.JspRequestProcessor;
import org.simpleframework.mvc.processor.impl.PreRequestProcessor;
import org.simpleframework.mvc.processor.impl.StaticResourceRequestProcessor;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.ArrayList;
import java.util.List;

@Slf4j
@WebServlet("/*")
public class DispatcherServlet extends HttpServlet {
    List<RequestProcessor> PROCESSOR =new ArrayList<RequestProcessor>();
    @Override
    public void init() throws ServletException {
       //因为DispatcherServlet只会用一次，所以做一点常驻变量的初始化操作
        // 1.初始化BeanContainer
        BeanContainer beanContainer = BeanContainer.getInstance();
        beanContainer.loadBeans("com.szh");
        if(beanContainer.isLoaded()){
            new AspectWeaver().doAop();
            DependencyInjector injector = new DependencyInjector();
            injector.doIoc();
        }else {
            log.error("容器初始化失败");
            throw new RuntimeException();
        }
        //2.初始化请求处理器责任链(按照顺序)
        PROCESSOR.add(new PreRequestProcessor());
        PROCESSOR.add(new StaticResourceRequestProcessor(getServletContext()));
        PROCESSOR.add(new JspRequestProcessor(getServletContext()));
        PROCESSOR.add(new ControllerRequestProcessor());

    }

    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) {
        //1.创建责任链对象实例
        RequestProcessorChain requestProcessorChain = new RequestProcessorChain(PROCESSOR.iterator(),req,resp);
        //2.通过责任链模式来依次调用请求处理器对请求进行处理
        try {
            requestProcessorChain.doRequestProcessorChain();
        } catch (Exception e) {
            log.error("http请求处理失败,请求路径:{}",req.getRequestURI(),e);
        }
        //3.对处理结果进行渲染
        try {
            requestProcessorChain.doRender();
        } catch (Exception e) {
            log.error("渲染失败",e);
        }
    }
}
