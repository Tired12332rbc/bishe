package com.xiaoniucr.service;

import com.xiaoniucr.common.vo.JSONReturn;
import com.xiaoniucr.common.vo.PageVo;
import com.xiaoniucr.entity.Employee;

import java.util.List;
import java.util.Map;


/**
 * 陪诊人员服务类
 */
public interface EmployeeService {
    

    /**
     * 陪诊人员分页
     * @param map
     * @return
     */
    PageVo page(Map map);

    /**
     * 添加陪诊人员陪诊人员
     * @param employee
     * @return
     */
    JSONReturn save(Employee employee);


    /**
     * 修改
     * @param employee
     * @return
     */
    JSONReturn update(Employee employee);



    /**
     * 删除陪诊人员
     * @param id
     * @return
     */
    Integer del(Integer id);



    /**
     * 根据ID查询陪诊人员信息
     * @param id
     * @return
     */
    Employee selectById(Integer id);


    /**
     * 评分排行
     * @param limit
     * @return
     */
    List<Employee> findScoreTopList(Integer limit);


    /**
     * 服务量排行
     * @param limit
     * @return
     */
    List<Employee> findOrderTopList(Integer limit);
}
