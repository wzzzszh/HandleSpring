package com.szh.entity.po;

import lombok.Data;

import java.util.Date;
@Data
public class HeadLine {
    //主键
    private Long lineId;
    //头条名称
    private String lineName;
    //头条链接
    private String lineLink;
    //头条图像
    private String lineImg;
    //优先级
    private Integer priority;
    //状态
    private Integer enableStatus;
    //创建时间
    private Date createTime;
    //最后修改时间
    private Date lastEditTime;

    public HeadLine(String lineName, String lineLink, String lineImg, Integer priority) {
        this.lineName = lineName;
        this.lineLink = lineLink;
        this.lineImg = lineImg;
        this.priority = priority;
    }

    public HeadLine() {
    }
}
