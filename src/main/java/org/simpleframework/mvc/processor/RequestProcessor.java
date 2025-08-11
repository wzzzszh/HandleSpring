package org.simpleframework.mvc.processor;

import org.simpleframework.mvc.RequestProcessorChain;

/**
 * 请求处理器
 */
public interface RequestProcessor {
    /**
     *
     * @param requestProcessorChain
     * @return
     */
    public boolean process(RequestProcessorChain requestProcessorChain) throws Exception;

}
