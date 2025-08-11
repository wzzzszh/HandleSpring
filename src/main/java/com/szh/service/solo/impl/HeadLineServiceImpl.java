package com.szh.service.solo.impl;

import com.szh.entity.dto.Result;
import com.szh.entity.po.HeadLine;
import com.szh.service.solo.HeadLineService;
import lombok.extern.slf4j.Slf4j;
import org.simpleframework.core.annotation.Service;

import java.util.ArrayList;
import java.util.List;
@Slf4j
@Service
public class HeadLineServiceImpl implements HeadLineService {
    @Override
    public Result<Boolean> addHeadLine(HeadLine headLine) {
        log.info("添加头条,参数:{}", headLine);
        Result<Boolean> result = new Result<>();
        result.setCode(200);
        result.setMsg("添加成功");
        result.setData(true);
        return result;
    }

    @Override
    public Result<Boolean> updateHeadLine(HeadLine headLine) {
//        throw new RuntimeException("更新头条");
        return null;
    }

    @Override
    public Result<Boolean> deleteHeadLine(Long headLineId) {
        return null;
    }

    @Override
    public HeadLine selectHeadLineById(Long headLineId) {
        return null;
    }

    @Override
    public Result<List<HeadLine>> selectHeadLineByPage(HeadLine headLineCondition, int pageNo, int pageSize) {
        List<HeadLine> headLineList = new ArrayList<>();
        HeadLine headLine = new HeadLine();
        headLine.setLineId(1L);
        headLine.setLineName("头条1");
        headLine.setLineLink("https://www.baidu.com");
        headLine.setLineImg("https://www.baidu.com");
        headLine.setPriority(1);
        headLine.setEnableStatus(1);
        HeadLine headLine2 = new HeadLine();
        headLine2.setLineId(2L);
        headLine2.setLineName("头条2");
        headLine2.setLineLink("https://www.baidu.com");
        headLine2.setLineImg("https://www.baidu.com");
        headLine2.setPriority(2);
        headLine2.setEnableStatus(1);
        headLineList.add(headLine);
        headLineList.add(headLine2);
        Result<List<HeadLine>> result = new Result<>();
        result.setCode(200);
        result.setMsg("查询成功");
        result.setData(headLineList);
        return result;
    }
}
