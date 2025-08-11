package com.szh.entity.dto;

import com.szh.entity.po.HeadLine;
import com.szh.entity.po.ShopCategory;
import lombok.Data;

import java.util.List;
@Data
public class MainPageInfoDTO {
    List<HeadLine> headLineList;
    List<ShopCategory> shopCategoryList;
}
