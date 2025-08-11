package org.simpleframework.mvc.processor.impl;

import lombok.extern.slf4j.Slf4j;
import org.simpleframework.mvc.RequestProcessorChain;
import org.simpleframework.mvc.processor.RequestProcessor;

/**
 * 预处理请求处理器,包括编码以及路径处理
 */
@Slf4j
public class PreRequestProcessor implements RequestProcessor {
    @Override
    public boolean process(RequestProcessorChain requestProcessorChain) throws Exception {
        //1.获取请求路径
        String requestPath = requestProcessorChain.getRequestPath();
        //2.处理路径
        if(requestPath.length()>1 && requestPath.endsWith("/")){
            requestPath = requestPath.substring(0, requestPath.length()-1);
        }
        //3.设置处理后的路径
        requestProcessorChain.setRequestPath(requestPath);
        //4.设置请求方法
        requestProcessorChain.setRequestMethod(requestProcessorChain.getRequest().getMethod());
        //5.设置请求编码
        requestProcessorChain.getRequest().setCharacterEncoding("UTF-8");
        //6.日志打印详细信息
        log.info("PreRequestProcessor请求路径:{}",requestPath);
        log.info("PreRequestProcessor请求方法:{}",requestProcessorChain.getRequestMethod());

        return true;
    }
}
