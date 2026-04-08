package com.xiaoniucr.common.vo;

import com.xiaoniucr.entity.Notice;

import java.util.List;

/**
 * 统计
 */
public class CountVo {

    /**
     * 总用户数量
     */
    private Integer totalUserNum;

    /**
     * 总陪诊师数量
     */
    private Integer totalEmployeeNum;

    /**
     * 总订单量
     */
    private Integer totalOrderNum;


    /**
     * 陪诊师数量统计
     */
    private List<EmployeeVo> employeeList;


    /**
     * 过去7天
     */
    private String[] dayList;

    /**
     * 营业额额
     */
    private List<Double> amountList;

    /**
     * 公告
     */
    private List<Notice> noticeList;

    public Integer getTotalUserNum() {
        return totalUserNum;
    }

    public void setTotalUserNum(Integer totalUserNum) {
        this.totalUserNum = totalUserNum;
    }

    public Integer getTotalEmployeeNum() {
        return totalEmployeeNum;
    }

    public void setTotalEmployeeNum(Integer totalEmployeeNum) {
        this.totalEmployeeNum = totalEmployeeNum;
    }

    public Integer getTotalOrderNum() {
        return totalOrderNum;
    }

    public void setTotalOrderNum(Integer totalOrderNum) {
        this.totalOrderNum = totalOrderNum;
    }

    public List<EmployeeVo> getEmployeeList() {
        return employeeList;
    }

    public void setEmployeeList(List<EmployeeVo> employeeList) {
        this.employeeList = employeeList;
    }

    public String[] getDayList() {
        return dayList;
    }

    public void setDayList(String[] dayList) {
        this.dayList = dayList;
    }

    public List<Double> getAmountList() {
        return amountList;
    }

    public void setAmountList(List<Double> amountList) {
        this.amountList = amountList;
    }

    public List<Notice> getNoticeList() {
        return noticeList;
    }

    public void setNoticeList(List<Notice> noticeList) {
        this.noticeList = noticeList;
    }
}
