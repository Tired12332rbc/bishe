package com.xiaoniucr.service.impl;

import com.xiaoniucr.common.dto.ItemDto;
import com.xiaoniucr.common.vo.JSONReturn;
import com.xiaoniucr.common.vo.PageVo;
import com.xiaoniucr.entity.Item;
import com.xiaoniucr.entity.Order;
import com.xiaoniucr.entity.Services;
import com.xiaoniucr.mapper.ItemMapper;
import com.xiaoniucr.mapper.OrderMapper;
import com.xiaoniucr.mapper.ServicesMapper;
import com.xiaoniucr.service.ItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.List;
import java.util.Map;

/**
 * 订单服务明细实现类
 */
@Service
public class ItemServiceImpl implements ItemService {

    @Autowired
    private OrderMapper orderMapper;

    @Autowired
    private ItemMapper itemMapper;

    @Autowired
    private ServicesMapper servicesMapper;

    @Override
    public PageVo page(Map map) {
        List<Item> list = itemMapper.findList(map);
        Integer total = itemMapper.findTotal(map);
        return new PageVo(total,list);
    }

    @Override
    public JSONReturn save(ItemDto itemDto) {

        itemMapper.deleteItem(itemDto.getOrderId());
        Order order = orderMapper.selectByPrimaryKey(itemDto.getOrderId());
        List<Integer> servicesIds = itemDto.getServicesIds();
        Double cost = 0.0;
        if(!CollectionUtils.isEmpty(servicesIds)){
            for(Integer servicesId :  servicesIds){
                Services services = servicesMapper.selectByPrimaryKey(servicesId);
                Item item = new Item();
                item.setOrderId(itemDto.getOrderId());
                item.setServicesId(servicesId);
                itemMapper.insert(item);
                cost = cost + services.getPrice();
            }
        }
        order.setAppointDate(itemDto.getAppointDate());
        order.setCost(cost);
        order.setStatus(0);
        orderMapper.updateByPrimaryKeySelective(order);
        return JSONReturn.success("保存成功！");
    }

    @Override
    public Integer del(Integer id) {
        return itemMapper.deleteByPrimaryKey(id);
    }

    @Override
    public Item selectById(Integer id) {
        return itemMapper.selectByPrimaryKey(id);
    }

    @Override
    public List<Item> findOrderItem(Integer orderId) {
        return itemMapper.findOrderItem(orderId);
    }
}
