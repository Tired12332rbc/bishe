package com.xiaoniucr.service.impl;

import com.xiaoniucr.common.vo.JSONReturn;
import com.xiaoniucr.common.vo.PageVo;
import com.xiaoniucr.entity.Employee;
import com.xiaoniucr.mapper.EmployeeMapper;
import com.xiaoniucr.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * 陪诊人员服务实现类
 */
@Service
public class EmployeeServiceImpl implements EmployeeService {

    @Autowired
    private EmployeeMapper employeeMapper;

    @Override
    public PageVo page(Map map) {
        List<Employee> list = employeeMapper.findList(map);
        Integer total = employeeMapper.findTotal(map);
        return new PageVo(total,list);
    }

    @Override
    public JSONReturn save(Employee employee) {
        //用户名查询
        Employee exist = employeeMapper.selectByUsername(employee.getUsername());
        if(exist != null){
            return JSONReturn.failed("用户名已存在，请重新输入！");
        }
        Date date = new Date();
        employee.setCreateTime(date);
        employee.setUpdateTime(date);
        employee.setStatus(0);
        //初始化性别
        employee.setSex(0);
        employee.setChecked(0);
        employee.setOrderNum(0);
        employee.setCollectNum(0);
        employee.setScore(0.0);
        employeeMapper.insert(employee);
        return JSONReturn.success("保存成功！");
    }

    @Override
    public JSONReturn update(Employee employee) {

        Employee u = employeeMapper.selectByPrimaryKey(employee.getId());
        if(employee.getUsername() != null && !u.getUsername().equals(employee.getUsername())){
            Employee exist = employeeMapper.selectByUsername(employee.getUsername());
            if(exist != null){
                return JSONReturn.failed("用户名已存在，请重新输入！");
            }
        }
        employee.setUpdateTime(new Date());
        employeeMapper.updateByPrimaryKeySelective(employee);
        return JSONReturn.success("更新成功！");
    }

    @Override
    public Integer del(Integer id) {
        return employeeMapper.deleteByPrimaryKey(id);
    }

    @Override
    public Employee selectById(Integer id) {
        return employeeMapper.selectByPrimaryKey(id);
    }


    @Override
    public List<Employee> findScoreTopList(Integer limit) {
        return employeeMapper.findScoreTopList(limit);
    }

    @Override
    public List<Employee> findOrderTopList(Integer limit) {
        return employeeMapper.findOrderTopList(limit);
    }
}
