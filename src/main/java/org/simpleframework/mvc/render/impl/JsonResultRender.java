package org.simpleframework.mvc.render.impl;

import com.google.gson.Gson;
import org.simpleframework.mvc.RequestProcessorChain;
import org.simpleframework.mvc.render.ResultRender;

import java.io.IOException;

/**
 * json结果渲染器
 */
public class JsonResultRender implements ResultRender {
    private Object jsonResult;
    public JsonResultRender(Object jsonResult) {
        this.jsonResult = jsonResult;
    }

    @Override
    public void render(RequestProcessorChain requestProcessorChain) throws Exception {
        //设置响应类型为json
        requestProcessorChain.getResponse().setContentType("application/json");
        //设置响应编码为utf-8
        requestProcessorChain.getResponse().setCharacterEncoding("UTF-8");
        try {
            //将结果转换为json字符串
            String json = new Gson().toJson(jsonResult);
            //将json字符串写入响应体
            requestProcessorChain.getResponse().getWriter().write(json);
            //刷新响应体
            requestProcessorChain.getResponse().getWriter().flush();
        } catch (IOException e) {
            throw new RuntimeException("json结果渲染失败", e);
        }
    }
}
