package com.xiaoniucr.controller.base;

import com.xiaoniucr.service.*;
import org.springframework.beans.factory.annotation.Autowired;

/**
 * 基础控制器
 */
public class BaseController {

    @Autowired
    public UserService userService;

    @Autowired
    public EmployeeService employeeService;

    @Autowired
    public NoticeService noticeService;

    @Autowired
    public AdminService adminService;

    @Autowired
    public FeedbackService feedbackService;

    @Autowired
    public HospitalService hospitalService;

    @Autowired
    public ServicesService servicesService;

    @Autowired
    public OrderService orderService;

    @Autowired
    public ItemService itemService;

    @Autowired
    public NewsService newsService;

}
