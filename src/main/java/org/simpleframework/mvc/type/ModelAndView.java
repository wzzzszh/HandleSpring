package org.simpleframework.mvc.type;
/**
 * 模型和视图
 */
import lombok.Data;

import java.util.HashMap;
import java.util.Map;

/**
 * 模型和视图
 */
@Data
public class ModelAndView {
    //页面路径
    private String view;
    //模型数据
    private Map<String, Object> modelMap = new HashMap<String, Object>();

    public ModelAndView setView(String view) {
        this.view = view;
        return this;
    }
    //modelAndView.setView(ViewName).addViewData(name,value)
    public ModelAndView addViewData(String key, Object value) {
        modelMap.put(key, value);
        return this;
    }
}
