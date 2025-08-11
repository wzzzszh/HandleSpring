package com.szh.service.combine.impl;

import com.szh.entity.dto.MainPageInfoDTO;
import com.szh.entity.dto.Result;
import com.szh.entity.po.HeadLine;
import com.szh.entity.po.ShopCategory;
import com.szh.service.combine.HeadLineShopCategoryCombineService;
import com.szh.service.solo.HeadLineService;
import com.szh.service.solo.ShopCategoryService;
import org.simpleframework.core.annotation.Service;
import org.simpleframework.inject.annotation.Autowired;

import java.util.List;
@Service
public class Demo implements HeadLineShopCategoryCombineService {

    public Result<MainPageInfoDTO> getMainPageInfo() {
        return null;
    }

}
