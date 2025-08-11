package com.szh.entity.dto;


import lombok.Data;

@Data
public class Result <T>{
    // 响应码,200表示成功
    private Integer code;
    // 响应信息
    private String msg;
    // 响应数据
    private T data;
}
