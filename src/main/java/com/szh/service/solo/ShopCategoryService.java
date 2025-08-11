package com.szh.service.solo;

import com.szh.entity.dto.Result;
import com.szh.entity.po.HeadLine;
import com.szh.entity.po.ShopCategory;

import java.util.List;

public interface ShopCategoryService {
    public Result<Boolean> addShopCategory(ShopCategory shopCategory);
    public Result<Boolean> updateShopCategory(ShopCategory shopCategory);
    public Result<Boolean> deleteShopCategory(Long shopCategoryId);
    public Result<ShopCategory> getShopCategoryById(Long shopCategoryId);
    public Result<List<ShopCategory>> getAllShopCategory(ShopCategory shopCategoryCondition,int pageNo,int pageSize);
}
