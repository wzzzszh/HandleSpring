package com.szh.service.solo.impl;

import com.szh.entity.dto.Result;
import com.szh.entity.po.ShopCategory;
import com.szh.service.solo.ShopCategoryService;
import org.simpleframework.core.annotation.Service;

import java.util.List;
@Service
public class ShopCategoryServiceImpl implements ShopCategoryService {
    @Override
    public Result<Boolean> addShopCategory(ShopCategory shopCategory) {
        return null;
    }

    @Override
    public Result<Boolean> updateShopCategory(ShopCategory shopCategory) {
        return null;
    }

    @Override
    public Result<Boolean> deleteShopCategory(Long shopCategoryId) {
        return null;
    }

    @Override
    public Result<ShopCategory> getShopCategoryById(Long shopCategoryId) {
        return null;
    }

    @Override
    public Result<List<ShopCategory>> getAllShopCategory(ShopCategory shopCategoryCondition, int pageNo, int pageSize) {
        return null;
    }
}
