package com.xiaoniucr.service.impl;

import com.xiaoniucr.common.vo.JSONReturn;
import com.xiaoniucr.common.vo.PageVo;
import com.xiaoniucr.entity.Collect;
import com.xiaoniucr.entity.Employee;
import com.xiaoniucr.mapper.CollectMapper;
import com.xiaoniucr.mapper.EmployeeMapper;
import com.xiaoniucr.service.CollectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * 收藏服务实现类
 */
@Service
public class CollectServiceImpl implements CollectService {

    @Autowired
    private CollectMapper collectMapper;

    @Autowired
    private EmployeeMapper employeeMapper;

    @Override
    public PageVo page(Map map) {
        List<Collect> list = collectMapper.findList(map);
        Integer total = collectMapper.findTotal(map);
        return new PageVo(total,list);
    }

    @Override
    public JSONReturn save(Collect collect) {

        Collect exist = collectMapper.selectExist(collect.getUserId(),collect.getEmployeeId());
        if(exist != null){
            return JSONReturn.failed("操作失败，您已收藏该陪诊师！");
        }
        Date date = new Date();
        collect.setCreateTime(date);
        collect.setUpdateTime(date);
        collectMapper.insert(collect);
        //收藏量+1
        Employee employee = employeeMapper.selectByPrimaryKey(collect.getEmployeeId());
        employee.setCollectNum(employee.getCollectNum() + 1);
        employeeMapper.updateByPrimaryKey(employee);
        return JSONReturn.success("收藏成功！");
    }

    @Override
    public Integer update(Collect collect) {
        collect.setUpdateTime(new Date());
        return collectMapper.updateByPrimaryKeySelective(collect);
    }

    @Override
    public Integer del(Integer id) {
        Collect collect = collectMapper.selectByPrimaryKey(id);
        //收藏量-1
        Employee employee = employeeMapper.selectByPrimaryKey(collect.getEmployeeId());
        employee.setCollectNum(employee.getCollectNum() - 1);
        employeeMapper.updateByPrimaryKey(employee);
        return collectMapper.deleteByPrimaryKey(id);
    }

    @Override
    public Collect selectById(Integer id) {
        return collectMapper.selectByPrimaryKey(id);
    }


}
