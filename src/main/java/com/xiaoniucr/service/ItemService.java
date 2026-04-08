package com.xiaoniucr.service;

import com.xiaoniucr.common.dto.ItemDto;
import com.xiaoniucr.common.vo.JSONReturn;
import com.xiaoniucr.common.vo.PageVo;
import com.xiaoniucr.entity.Item;

import java.util.List;
import java.util.Map;

/**
 * 订单服务明细 服务
 */
public interface ItemService {


    /**
     * 订单服务明细分页
     * @param map
     * @return
     */
    PageVo page(Map map);

    /**
     * 添加订单服务明细
     * @param itemDto
     * @return
     */
    JSONReturn save(ItemDto itemDto);



    /**
     * 删除订单服务明细
     * @param id
     * @return
     */
    Integer del(Integer id);



    /**
     * 根据ID查询订单服务明细
     * @param id
     * @return
     */
    Item selectById(Integer id);


    /**
     * 查找订单下已选服务
     * @param orderId
     * @return
     */
    List<Item> findOrderItem(Integer orderId);

}
