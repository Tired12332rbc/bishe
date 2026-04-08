package com.xiaoniucr.service;

import com.xiaoniucr.common.vo.JSONReturn;
import com.xiaoniucr.common.vo.PageVo;
import com.xiaoniucr.entity.Order;

import java.util.Map;


/**
 * 预约订单服务类
 */
public interface OrderService {


    /**
     * 预约订单分页
     * @param map
     * @return
     */
    PageVo page(Map map);

    /**
     * 添加预约订单
     * @param order
     * @return
     */
    JSONReturn save(Order order);

    /**
     * 更新预约订单
     * @param order
     * @return
     */
    JSONReturn update(Order order);


    /**
     * 删除预约订单
     * @param id
     * @return
     */
    Integer del(Integer id);



    /**
     * 根据ID查询预约订单
     * @param id
     * @return
     */
    Order selectById(Integer id);

    /**
     * 接单
     * @param order
     * @return
     */
    JSONReturn receive(Order order);

    /**
     * 订单完成
     * @param id
     * @return
     */
    JSONReturn finish(Integer id);

    /**
     * 标记完成
     * @param id
     * @return
     */
    JSONReturn pay(Integer id);

    /**
     * 订单取消
     * @param order
     * @return
     */
    JSONReturn cancel(Order order);


}
