package com.xiaoniucr.mapper;

import com.xiaoniucr.entity.Evaluate;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * 陪诊师评价持久化层
 */
public interface EvaluateMapper {
    /**
     * 根据ID删除记录
     * @param id
     * @return
     */
    int deleteByPrimaryKey(Integer id);

    /**
     * 全部字段保存记录
     * @param record
     * @return
     */
    int insert(Evaluate record);

    /**
     * 部分字段保存记录
     * @param record
     * @return
     */
    int insertSelective(Evaluate record);

    /**
     * 根据ID查询记录
     * @param id
     * @return
     */
    Evaluate selectByPrimaryKey(Integer id);

    /**
     * 部分字段更新记录
     * @param record
     * @return
     */
    int updateByPrimaryKeySelective(Evaluate record);

    /**
     * 全部字段更新记录
     * @param record
     * @return
     */
    int updateByPrimaryKey(Evaluate record);


    /**
     * 查询评论
     * @param map
     * @return
     */
    List<Evaluate> findList(Map map);

    /**
     * 统计评论
     * @param map
     * @return
     */
    Integer findTotal(Map map);


    /**
     * 计算平均分
     * @param employeeId
     * @return
     */
    Double countAvgScore(@Param(value = "employeeId")Integer employeeId);


    /**
     * 统计评分
     * @param score
     * @return
     */
    Integer countByScore(@Param(value = "score")Integer score);
}