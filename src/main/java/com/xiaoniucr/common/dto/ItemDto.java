package com.xiaoniucr.common.dto;

import java.util.Date;
import java.util.List;

/**
 * 服务项目保存参数
 */
public class ItemDto {

    /**
     * 订单ID
     */
    private Integer orderId;

    /**
     * 就诊日期
     */
    private Date appointDate;

    /**
     * 服务ID
     */
    private List<Integer> servicesIds;


    public Integer getOrderId() {
        return orderId;
    }

    public void setOrderId(Integer orderId) {
        this.orderId = orderId;
    }

    public Date getAppointDate() {
        return appointDate;
    }

    public void setAppointDate(Date appointDate) {
        this.appointDate = appointDate;
    }

    public List<Integer> getServicesIds() {
        return servicesIds;
    }

    public void setServicesIds(List<Integer> servicesIds) {
        this.servicesIds = servicesIds;
    }
}
