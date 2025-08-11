package com.szh.controller.frontend;

import com.szh.entity.dto.MainPageInfoDTO;
import com.szh.entity.dto.Result;
import com.szh.service.combine.HeadLineShopCategoryCombineService;
import lombok.Getter;
import lombok.extern.slf4j.Slf4j;
import org.simpleframework.core.annotation.Controller;
import org.simpleframework.inject.annotation.Autowired;
import org.simpleframework.mvc.annotation.RequestMapping;
import org.simpleframework.mvc.annotation.ResponseBody;
import org.simpleframework.mvc.type.RequestMethod;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
@Controller
@Getter
@RequestMapping(value = "/mainpage")
@Slf4j
public class MainPageController {
    @Autowired(value = "HeadLineShopCategoryCombineServiceImpl")
    private HeadLineShopCategoryCombineService headLineShopCategoryCombineService;
    /**
     * 获取首页信息
     * @return
     */
    @ResponseBody
    @RequestMapping(value = "/get",method = RequestMethod.GET)
    public Result<MainPageInfoDTO> getMainPageInfo
            () {
        log.info("获取首页信息");
        Result<MainPageInfoDTO> result = new Result<>();
        result.setCode(200);
        result.setMsg("成功");
        return result;
//        return headLineShopCategoryCombineService.getMainPageInfo();
    }
    @RequestMapping(value = "/test",method = RequestMethod.GET)
    public void test() {
        throw new RuntimeException("抛出异常的测试");
    }
}
