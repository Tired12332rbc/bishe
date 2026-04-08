package com.xiaoniucr.service;

import com.xiaoniucr.common.vo.PageVo;
import com.xiaoniucr.entity.Hospital;

import java.util.List;
import java.util.Map;

/**
 * 医院服务
 */
public interface HospitalService {


    /**
     * 医院分页
     * @param map
     * @return
     */
    PageVo page(Map map);

    /**
     * 添加医院
     * @param hospital
     * @return
     */
    Integer save(Hospital hospital);

    /**
     * 更新医院
     * @param hospital
     * @return
     */
    Integer update(Hospital hospital);


    /**
     * 删除医院
     * @param id
     * @return
     */
    Integer del(Integer id);



    /**
     * 根据ID查询医院
     * @param id
     * @return
     */
    Hospital selectById(Integer id);




    /**
     * 所有医院
     * @return
     */
    List<Hospital> findAll();


}
