package com.xiaoniucr.service.impl;

import com.xiaoniucr.common.vo.JSONReturn;
import com.xiaoniucr.common.vo.PageVo;
import com.xiaoniucr.entity.*;
import com.xiaoniucr.mapper.*;
import com.xiaoniucr.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * 预约订单服务实现类
 */
@Service
public class OrderServiceImpl implements OrderService {

    @Autowired
    private OrderMapper orderMapper;

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private EmployeeMapper employeeMapper;

    @Autowired
    private ServicesMapper servicesMapper;

    @Autowired
    private ItemMapper itemMapper;


    @Override
    public PageVo page(Map map) {
        List<Order> list = orderMapper.findList(map);
        Integer total = orderMapper.findTotal(map);
        return new PageVo(total,list);
    }

    @Override
    public JSONReturn save(Order order) {
        Date date = new Date();
        order.setStatus(0);
        order.setCost(0.0);
        order.setOrderNo("P"+ System.currentTimeMillis());
        order.setCreateTime(date);
        order.setUpdateTime(date);
        orderMapper.insert(order);
        Double cost = 0.0;
        for(Integer servicesId :  order.getServicesIds()){
            Services services = servicesMapper.selectByPrimaryKey(servicesId);
            Item item = new Item();
            item.setOrderId(order.getId());
            item.setServicesId(servicesId);
            itemMapper.insert(item);
            cost = cost + services.getPrice();
        }
        order.setCost(cost);
        orderMapper.updateByPrimaryKeySelective(order);
        return JSONReturn.success("预约成功！");
    }

    @Override
    public JSONReturn update(Order order) {
        itemMapper.deleteItem(order.getId());
        Double cost = 0.0;
        for(Integer servicesId :  order.getServicesIds()){
            Services services = servicesMapper.selectByPrimaryKey(servicesId);
            Item item = new Item();
            item.setOrderId(order.getId());
            item.setServicesId(servicesId);
            itemMapper.insert(item);
            cost = cost + services.getPrice();
        }
        order.setCost(cost);
        order.setUpdateTime(new Date());
        orderMapper.updateByPrimaryKeySelective(order);
        return JSONReturn.success("预约成功！");
    }

    @Override
    public Integer del(Integer id) {
        return orderMapper.deleteByPrimaryKey(id);
    }

    @Override
    public Order selectById(Integer id) {
        return orderMapper.selectByPrimaryKey(id);
    }

    @Override
    public JSONReturn receive(Order order) {
        Order o = orderMapper.selectByPrimaryKey(order.getId());
        if(o.getStatus() != 0){
            return JSONReturn.failed("该订单已完成或取消！");
        }
        order.setStatus(1);
        orderMapper.updateByPrimaryKeySelective(order);
        return JSONReturn.success("已接单！");
    }

    @Override
    public JSONReturn finish(Integer id) {

        Order order = orderMapper.selectByPrimaryKey(id);
        if(order.getStatus() != 1){
            return JSONReturn.failed("改订单已完成或取消！");
        }
        //服务量+1
        Employee employee = employeeMapper.selectByPrimaryKey(order.getEmployeeId());
        employee.setOrderNum(employee.getOrderNum() + 1);
        employeeMapper.updateByPrimaryKeySelective(employee);
        //订单状态更新
        order.setStatus(2);
        orderMapper.updateByPrimaryKeySelective(order);
        return JSONReturn.success("订单已完成！");
    }

    @Override
    public JSONReturn pay(Integer id) {
        Order order = orderMapper.selectByPrimaryKey(id);
        if(order.getStatus() != 2){
            return JSONReturn.failed("改订单已完成或取消！");
        }
        User user = userMapper.selectByPrimaryKey(order.getUserId());
        if(order.getCost() > user.getAmount()){
            return JSONReturn.failed("账户余额不足，请充值！");
        }
        user.setAmount(user.getAmount() - order.getCost());
        userMapper.updateByPrimaryKeySelective(user);
        order.setStatus(3);
        orderMapper.updateByPrimaryKeySelective(order);
        return JSONReturn.success("缴费成功！");
    }

    @Override
    public JSONReturn cancel(Order order) {
        Order o = orderMapper.selectByPrimaryKey(order.getId());
        if(o.getStatus() != 0){
            return JSONReturn.failed("该订单已完成或取消！");
        }
        order.setStatus(4);
        orderMapper.updateByPrimaryKeySelective(order);
        return JSONReturn.success("订单已取消！");
    }

}
