package com.xiaoniucr.mapper;

import com.xiaoniucr.entity.Services;

import java.util.List;
import java.util.Map;

/**
 * 服务项目持久化层
 */
public interface ServicesMapper {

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
    int insert(Services record);

    /**
     * 部分字段保存记录
     * @param record
     * @return
     */
    int insertSelective(Services record);

    /**
     * 根据Id查询记录
     * @param id
     * @return
     */
    Services selectByPrimaryKey(Integer id);

    /**
     * 部分字段更新记录信息
     * @param record
     * @return
     */
    int updateByPrimaryKeySelective(Services record);

    /**
     * 全部字段更新记录信息
     * @param record
     * @return
     */
    int updateByPrimaryKey(Services record);


    /**
     * 查询记录
     * @param map
     * @return
     */
    List<Services> findList(Map map);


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
    List<Services> findAll();
}