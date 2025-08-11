package com.szh.controller.superadmin;

import com.szh.entity.dto.Result;
import com.szh.entity.po.ShopCategory;
import com.szh.service.solo.ShopCategoryService;
import org.simpleframework.core.annotation.Controller;
import org.simpleframework.inject.annotation.Autowired;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.List;
@Controller
public class ShopCategoryOperationController {
    @Autowired
    private ShopCategoryService shopCategoryService;

    public Result<Boolean> addShopCategory(HttpServletRequest request, HttpServletResponse response) {
        return shopCategoryService.addShopCategory(new ShopCategory());
    }

    public Result<Boolean> updateShopCategory(HttpServletRequest request, HttpServletResponse response) {
        return shopCategoryService.updateShopCategory(new ShopCategory());
    }

    public Result<Boolean> deleteShopCategory(HttpServletRequest request, HttpServletResponse response) {
        return shopCategoryService.deleteShopCategory(1L);
    }

    public Result<ShopCategory> getShopCategoryById(HttpServletRequest request, HttpServletResponse response) {
        return shopCategoryService.getShopCategoryById(1L);
    }

    public Result<List<ShopCategory>> getAllShopCategory(HttpServletRequest request, HttpServletResponse response) {
        return shopCategoryService.getAllShopCategory(new ShopCategory(), 1, 10);
    }
}
