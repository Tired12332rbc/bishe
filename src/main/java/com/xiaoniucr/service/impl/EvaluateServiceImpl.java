package com.xiaoniucr.service.impl;

import com.xiaoniucr.common.vo.JSONReturn;
import com.xiaoniucr.common.vo.PageVo;
import com.xiaoniucr.entity.Employee;
import com.xiaoniucr.entity.Evaluate;
import com.xiaoniucr.mapper.EmployeeMapper;
import com.xiaoniucr.mapper.EvaluateMapper;
import com.xiaoniucr.service.EvaluateService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * 陪诊师评价服务实现类
 */
@Service
public class EvaluateServiceImpl implements EvaluateService {

    @Autowired
    private EvaluateMapper evaluateMapper;

    @Autowired
    private EmployeeMapper employeeMapper;


    @Override
    public PageVo page(Map map) {
        List<Evaluate> list = evaluateMapper.findList(map);
        Integer total = evaluateMapper.findTotal(map);
        return new PageVo(total,list);
    }

    @Override
    public JSONReturn save(Evaluate evaluate) {
        Date date = new Date();
        evaluate.setStatus(0);
        evaluate.setCreateTime(date);
        evaluate.setUpdateTime(date);
        evaluateMapper.insert(evaluate);
        //重新计算平均分
        Employee employee = employeeMapper.selectByPrimaryKey(evaluate.getEmployeeId());
        Double scoreAvg = evaluateMapper.countAvgScore(evaluate.getEmployeeId());
        employee.setScore(scoreAvg);
        employeeMapper.updateByPrimaryKey(employee);
        return JSONReturn.success("保存成功！");
    }

    @Override
    public Integer update(Evaluate evaluate) {
        evaluate.setUpdateTime(new Date());
        return evaluateMapper.updateByPrimaryKeySelective(evaluate);
    }

    @Override
    public JSONReturn del(Integer id) {
        Integer rows =  evaluateMapper.deleteByPrimaryKey(id);
        return rows  > 0 ? JSONReturn.success("删除成功！") : JSONReturn.failed("操作失败！");
    }

    @Override
    public Evaluate selectById(Integer id) {
        return evaluateMapper.selectByPrimaryKey(id);
    }
}
