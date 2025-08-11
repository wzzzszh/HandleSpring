package org.simpleframework.mvc;

import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.simpleframework.mvc.processor.RequestProcessor;
import org.simpleframework.mvc.render.ResultRender;
import org.simpleframework.mvc.render.impl.DefaultResultRender;
import org.simpleframework.mvc.render.impl.InternalErrorResultRender;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.Iterator;
import java.util.List;

/**
 * 1.以责任链的模式执行注册的请求处理
 * 2.委派给特定的Render实例对处理后的结果进行渲染
 */
@Data
@Slf4j
public class RequestProcessorChain {
    private Iterator<RequestProcessor> processorIterator;
    private HttpServletRequest request;
    private HttpServletResponse response;
    private List<RequestProcessor> processorList;
    private String requestPath;
    private String requestMethod;
    private int responseCode;
    private ResultRender resultRender;


    public RequestProcessorChain(Iterator<RequestProcessor> processorIterator, HttpServletRequest request, HttpServletResponse response) {
        this.processorIterator = processorIterator;
        this.request = request;
        this.response = response;
        this.requestPath = request.getPathInfo();
        this.requestMethod = request.getMethod();
        this.responseCode = HttpServletResponse.SC_OK;
    }
    /**
     * 以责任链的模式执行注册的请求处理
     */
    public void doRequestProcessorChain() {
        //1.通过迭代器遍历请求处理器责任链
        while (processorIterator.hasNext()){
            RequestProcessor processor = processorIterator.next();
            try {
                if(!processor.process(this)){
                    //2.直到某个请求处理器执行后返回false
                    break;
                }
            } catch (Exception e) {
                //3.否则使用默认的InternalErrorResultRender
                this.resultRender = new InternalErrorResultRender(e.getMessage());
//                responseCode = HttpServletResponse.SC_INTERNAL_SERVER_ERROR;
                log.error("doRequestProcessorChain请求处理失败,请求路径:{}",requestPath,e);
            }
        }


    }
    /**
     * 执行处理器
     */

    public void doRender() {
        //1.如果没有设置渲染器,则使用默认的InternalErrorResultRender
        if(this.resultRender == null){
            this.resultRender = new DefaultResultRender();
        }
        //2.调用渲染器对结果进行渲染
        try {
             this.resultRender.render(this);
        } catch (Exception e) {
            log.error("doRender渲染失败,请求路径:{}",requestPath,e);
            throw new RuntimeException(e);
        }
    }
}
