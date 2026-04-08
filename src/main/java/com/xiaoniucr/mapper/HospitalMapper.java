package com.xiaoniucr.mapper;

import com.xiaoniucr.entity.Hospital;

import java.util.List;
import java.util.Map;

/**
 * 医院信息持久化层
 */
public interface HospitalMapper {

    /**
     * 根据ID删除记录
     * @param id
     * @return
     */
    int deleteByPrimaryKey(Integer id);

    /**
     * 全量字段保存记录
     * @param record
     * @return
     */
    int insert(Hospital record);

    /**
     * 部分字段保存记录
     * @param record
     * @return
     */
    int insertSelective(Hospital record);

    /**
     * 根据Id查询记录
     * @param id
     * @return
     */
    Hospital selectByPrimaryKey(Integer id);

    /**
     * 部分字段更新记录信息
     * @param record
     * @return
     */
    int updateByPrimaryKeySelective(Hospital record);

    /**
     * 全部字段更新记录信息
     * @param record
     * @return
     */
    int updateByPrimaryKey(Hospital record);


    /**
     * 查询记录
     * @param map
     * @return
     */
    List<Hospital> findList(Map map);


    /**
     * 统计记录
     * @param map
     * @return
     */
    Integer findTotal(Map map);



    /**
     * 所有
     * @return
     */
    List<Hospital> findAll();

}