package com.szh.service.combine.impl;

import com.szh.entity.dto.MainPageInfoDTO;
import com.szh.entity.dto.Result;
import com.szh.entity.po.HeadLine;
import com.szh.entity.po.ShopCategory;
import com.szh.service.combine.HeadLineShopCategoryCombineService;
import com.szh.service.solo.HeadLineService;
import com.szh.service.solo.ShopCategoryService;
import lombok.extern.slf4j.Slf4j;
import org.simpleframework.core.annotation.Service;
import org.simpleframework.inject.annotation.Autowired;

import java.util.Collections;
import java.util.List;
@Slf4j
@Service
public class HeadLineShopCategoryCombineServiceImpl implements HeadLineShopCategoryCombineService {
    @Autowired
    private HeadLineService headLineService;
    @Autowired
    private ShopCategoryService shopCategoryService;
    @Override
    public Result<MainPageInfoDTO> getMainPageInfo() {
        System.out.println("getMainPageInfo方法执行了: ");
        //1.获取头条列表
        HeadLine headLineCondition = new HeadLine();
        headLineCondition.setEnableStatus(1);
        Result<List<HeadLine>> headLineList = headLineService.selectHeadLineByPage(headLineCondition, 0, 10);
        log.info("headLineList: {}", headLineList);
        //2.获取店铺类别列表
        ShopCategory shopCategoryCondition = new ShopCategory();
        shopCategoryCondition.setShopCategoryId(100L);
        shopCategoryCondition.setShopCategoryName("测试头条");
        Result<List<ShopCategory>> shopCategoryList = shopCategoryService.getAllShopCategory(shopCategoryCondition, 0, 10);

        shopCategoryList.setCode(200);
        shopCategoryList.setMsg("成功");
        log.info("shopCategoryList: {}", shopCategoryList);
        //3.封装MainPageInfoDTO
        Result<MainPageInfoDTO> result = MergeMainPageInfoDTO(headLineList, shopCategoryList);

        return result;
    }
    private Result<MainPageInfoDTO> MergeMainPageInfoDTO(Result<List<HeadLine>> headLineList, Result<List<ShopCategory>> shopCategoryList) {
        List<HeadLine> headLines = headLineList.getData();
        List<ShopCategory> shopCategories = shopCategoryList.getData();
        MainPageInfoDTO mainPageInfoDTO = new MainPageInfoDTO();
        // 即使为 null，也设置空集合，而不是什么都不做
        if (headLines != null) {
            mainPageInfoDTO.setHeadLineList(headLines);
        } else {
            mainPageInfoDTO.setHeadLineList(Collections.emptyList()); // 避免 NPE
        }

        if (shopCategories != null) {
            mainPageInfoDTO.setShopCategoryList(shopCategories);
        } else {
            mainPageInfoDTO.setShopCategoryList(Collections.emptyList()); // 避免 NPE
        }

        Result<MainPageInfoDTO> result = new Result<>();
        result.setData(mainPageInfoDTO);
        return result;
    }
}
