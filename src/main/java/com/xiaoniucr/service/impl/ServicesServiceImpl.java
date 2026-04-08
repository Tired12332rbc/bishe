package com.xiaoniucr.service.impl;

import com.xiaoniucr.common.vo.PageVo;
import com.xiaoniucr.entity.Services;
import com.xiaoniucr.mapper.ServicesMapper;
import com.xiaoniucr.service.ServicesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * 服务项目实现类
 */
@Service
public class ServicesServiceImpl implements ServicesService {

    @Autowired
    private ServicesMapper servicesMapper;


    @Override
    public PageVo page(Map map) {
        List<Services> list = servicesMapper.findList(map);
        Integer total = servicesMapper.findTotal(map);
        return new PageVo(total,list);
    }

    @Override
    public Integer save(Services services) {
        Date date = new Date();
        services.setCreateTime(date);
        services.setUpdateTime(date);
        return servicesMapper.insert(services);
    }

    @Override
    public Integer update(Services services) {
        services.setUpdateTime(new Date());
        return servicesMapper.updateByPrimaryKeySelective(services);
    }

    @Override
    public Integer del(Integer id) {
        return servicesMapper.deleteByPrimaryKey(id);
    }

    @Override
    public Services selectById(Integer id) {
        return servicesMapper.selectByPrimaryKey(id);
    }

    @Override
    public List<Services> findAll() {
        return servicesMapper.findAll();
    }
}
