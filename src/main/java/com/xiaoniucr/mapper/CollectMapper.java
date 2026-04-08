package com.xiaoniucr.mapper;

import com.xiaoniucr.entity.Collect;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * 陪诊师收藏持久化层
 */
public interface CollectMapper {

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
    int insert(Collect record);

    /**
     * 部分字段保存记录
     * @param record
     * @return
     */
    int insertSelective(Collect record);

    /**
     * 根据ID查询记录
     * @param id
     * @return
     */
    Collect selectByPrimaryKey(Integer id);

    /**
     * 部分字段更新记录
     * @param record
     * @return
     */
    int updateByPrimaryKeySelective(Collect record);

    /**
     * 全部字段更新记录
     * @param record
     * @return
     */
    int updateByPrimaryKey(Collect record);



    /**
     * 查询列表
     * @param map
     * @return
     */
    List<Collect> findList(Map map);

    /**
     * 统计评论
     * @param map
     * @return
     */
    Integer findTotal(Map map);


    /**
     * 查询是否已存在
     * @param userId
     * @param employeeId
     * @return
     */
    Collect selectExist(@Param(value = "userId")Integer userId, @Param(value = "employeeId")Integer employeeId);
}