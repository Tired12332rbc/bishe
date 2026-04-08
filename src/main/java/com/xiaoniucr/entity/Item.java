package com.xiaoniucr.entity;

import java.io.Serializable;

/**
 * 订单服务明细表
 * 对应表t_item
 * create by Lenovo
 */
public class Item implements Serializable {
    /**
     * 订单服务明细ID
     */
    private Integer id;

    /**
     * 订单ID
     */
    private Integer orderId;

    /**
     * 服务ID
     */
    private Integer servicesId;


    /**
     * 冗余字段 -- 服务名称
     */
    private String serviceName;

    /**
     * 冗余字段 -- 价格
     */
    private Double price;


    /**
     * 冗余字段 -- 单位
     */
    private String unit;

    private static final long serialVersionUID = 1L;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getOrderId() {
        return orderId;
    }

    public void setOrderId(Integer orderId) {
        this.orderId = orderId;
    }

    public Integer getServicesId() {
        return servicesId;
    }

    public void setServicesId(Integer servicesId) {
        this.servicesId = servicesId;
    }

    public String getServiceName() {
        return serviceName;
    }

    public void setServiceName(String serviceName) {
        this.serviceName = serviceName;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }
}