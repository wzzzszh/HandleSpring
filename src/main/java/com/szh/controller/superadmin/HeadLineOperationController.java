package com.szh.controller.superadmin;

import com.szh.entity.dto.Result;
import com.szh.entity.po.HeadLine;
import com.szh.service.solo.HeadLineService;
import org.simpleframework.core.annotation.Controller;
import org.simpleframework.inject.annotation.Autowired;
import org.simpleframework.mvc.annotation.RequestMapping;
import org.simpleframework.mvc.annotation.RequestParam;
import org.simpleframework.mvc.annotation.ResponseBody;
import org.simpleframework.mvc.type.ModelAndView;
import org.simpleframework.mvc.type.RequestMethod;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.List;
@Controller
@RequestMapping(value = "/headline")
public class HeadLineOperationController {
    @Autowired(value = "HeadLineServiceImpl")
    private HeadLineService headLineService;

        /**
         * 添加头条
         *
         * @param
         * @return
         */
        @RequestMapping(value = "/addHeadLine", method = RequestMethod.POST)
        public ModelAndView addHeadLine(@RequestParam("lineName") String lineName,
                                        @RequestParam("lineLink")  String lineLink,
                                        @RequestParam("lineImg") String lineImg,
                                        @RequestParam("priority") Integer priority) {
            //TODO: 从request中获取参数,参数校验,封装成HeadLine对象,调用headLineService.addHeadLine()方法
//            return headLineService.addHeadLine(new HeadLine());
           Result<Boolean> result = headLineService.addHeadLine(new HeadLine(lineName, lineLink, lineImg, priority));
           ModelAndView modelAndView = new ModelAndView();
           modelAndView.setView("test.jsp").addViewData("result", result);
           return modelAndView;
        }

        /**
         * 修改头条
         *
         * @param
         * @return
         */
        @RequestMapping(value = "/updateHeadLine", method = RequestMethod.POST)
        public Result<Boolean> updateHeadLine(HttpServletRequest request, HttpServletResponse response) {
            return headLineService.updateHeadLine(new HeadLine());
        }

        /**
         * 删除头条
         *
         * @param
         * @return
         */

//        public Result<Boolean> deleteHeadLine(HttpServletRequest request, HttpServletResponse response) {
//            return headLineService.deleteHeadLine(1L);
//        }
        @RequestMapping(value = "/remove", method = RequestMethod.GET)
        public void removeHeadLine() {
            System.out.println("删除头条成功");
        }

        /**
         * 根据头条id查询头条
         *
         * @param
         * @return
         */
        public HeadLine selectHeadLineById(HttpServletRequest request, HttpServletResponse response) {
            return headLineService.selectHeadLineById(1L);
        }

        /**
         * 查询头条列表
         *
         * @param
         * @param
         * @param
         * @return
         */
        @RequestMapping(value = "/selectHeadLineByPage", method = RequestMethod.GET)
        @ResponseBody
        public Result<List<HeadLine>> selectHeadLineByPage() {
            return headLineService.selectHeadLineByPage(new HeadLine(), 1, 10);
        }

}
