package org.simpleframework.mvc.render;

import org.simpleframework.mvc.RequestProcessorChain;

/**
 * 渲染结果的接口
 */
public interface ResultRender {
    /**
     * 渲染结果
     * @param requestProcessorChain 请求处理器链
     * @throws Exception 异常
     */
    void render(RequestProcessorChain requestProcessorChain) throws Exception;
}
