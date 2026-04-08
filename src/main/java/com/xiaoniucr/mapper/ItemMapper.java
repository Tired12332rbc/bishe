package com.xiaoniucr.mapper;

import com.xiaoniucr.entity.Item;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * 订单服务明细持久化层
 */
public interface ItemMapper {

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
    int insert(Item record);

    /**
     * 部分字段保存记录
     * @param record
     * @return
     */
    int insertSelective(Item record);

    /**
     * 根据Id查询记录
     * @param id
     * @return
     */
    Item selectByPrimaryKey(Integer id);

    /**
     * 部分字段更新记录信息
     * @param record
     * @return
     */
    int updateByPrimaryKeySelective(Item record);

    /**
     * 全部字段更新记录信息
     * @param record
     * @return
     */
    int updateByPrimaryKey(Item record);


    /**
     * 查询记录
     * @param map
     * @return
     */
    List<Item> findList(Map map);


    /**
     * 统计记录
     * @param map
     * @return
     */
    Integer findTotal(Map map);



    /**
     * 查询已选服务
     * @param orderId 订单ID
     * @return
     */
    List<Item> findOrderItem(@Param(value = "orderId")Integer orderId);


    /**
     * 删除已选服务
     * @param orderId
     * @return
     */
    int deleteItem(@Param(value = "orderId")Integer orderId);
    
}