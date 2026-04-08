package com.xiaoniucr.service.impl;

import com.xiaoniucr.common.vo.PageVo;
import com.xiaoniucr.entity.Hospital;
import com.xiaoniucr.mapper.HospitalMapper;
import com.xiaoniucr.service.HospitalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * 医院服务实现类
 */
@Service
public class HospitalServiceImpl implements HospitalService {

    @Autowired
    private HospitalMapper hospitalMapper;


    @Override
    public PageVo page(Map map) {
        List<Hospital> list = hospitalMapper.findList(map);
        Integer total = hospitalMapper.findTotal(map);
        return new PageVo(total,list);
    }

    @Override
    public Integer save(Hospital hospital) {
        Date date = new Date();
        hospital.setCreateTime(date);
        hospital.setUpdateTime(date);
        return hospitalMapper.insert(hospital);
    }

    @Override
    public Integer update(Hospital hospital) {
        hospital.setUpdateTime(new Date());
        return hospitalMapper.updateByPrimaryKeySelective(hospital);
    }

    @Override
    public Integer del(Integer id) {
        return hospitalMapper.deleteByPrimaryKey(id);
    }

    @Override
    public Hospital selectById(Integer id) {
        return hospitalMapper.selectByPrimaryKey(id);
    }

    @Override
    public List<Hospital> findAll() {
        return hospitalMapper.findAll();
    }




}
