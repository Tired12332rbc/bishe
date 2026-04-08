package com.xiaoniucr.mapper;

import com.xiaoniucr.entity.Order;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * 预约订单持久化层
 */
public interface OrderMapper {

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
    int insert(Order record);

    /**
     * 部分字段保存记录
     * @param record
     * @return
     */
    int insertSelective(Order record);

    /**
     * 根据Id查询记录
     * @param id
     * @return
     */
    Order selectByPrimaryKey(Integer id);

    /**
     * 部分字段更新记录信息
     * @param record
     * @return
     */
    int updateByPrimaryKeySelective(Order record);

    /**
     * 全部字段更新记录信息
     * @param record
     * @return
     */
    int updateByPrimaryKey(Order record);


    /**
     * 查询记录
     * @param map
     * @return
     */
    List<Order> findList(Map map);


    /**
     * 统计记录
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
     * 统计营业额
     * @param employeeId
     * @param beginTime
     * @param endTime
     * @return
     */
    Double sumByDate(@Param(value = "employeeId")Integer employeeId,
                     @Param(value = "beginTime")String beginTime,
                     @Param(value = "endTime")String endTime);



    /**
     * 统计总的订单数
     * @return
     */
    Integer countTotal();
}