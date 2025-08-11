package com.szh.entity.po;

import lombok.Data;

import java.util.Date;
@Data
public class ShopCategory {
    //主键ID
    private Long shopCategoryId;
    //店铺类别名称
    private String shopCategoryName;
    //店铺类别描述
    private String shopCategoryDesc;
    //店铺类别图片
    private String shopCategoryImg;
    //店铺类别权重
    private Integer priority;
    //创建时间
    private Date createTime;
    //最后修改时间
    private Date lastEditTime;
    //父级店铺类别
    private ShopCategory parent;
}
