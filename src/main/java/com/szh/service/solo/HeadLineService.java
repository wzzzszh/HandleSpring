package com.szh.service.solo;

import com.szh.entity.dto.Result;
import com.szh.entity.po.HeadLine;

import java.util.List;

public interface HeadLineService {
    /**
     * 添加头条
     * @param headLine
     * @return
     */
    public Result<Boolean> addHeadLine(HeadLine headLine);
    /**
     * 修改头条
     * @param headLine
     * @return
     */
    public Result<Boolean> updateHeadLine(HeadLine headLine);

    /**
     * 删除头条
     * @param headLineId
     * @return
     */
    public Result<Boolean> deleteHeadLine(Long headLineId);
    /**
     * 根据头条id查询头条
     * @param headLineId
     * @return
     */
    public HeadLine selectHeadLineById(Long headLineId);
    /**
     * 查询头条列表
     * @param headLineCondition
     * @param pageNo
     * @param pageSize
     * @return
     */
    public Result<List<HeadLine>> selectHeadLineByPage(HeadLine headLineCondition,int pageNo, int pageSize);
}
