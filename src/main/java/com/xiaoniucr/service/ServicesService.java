package com.xiaoniucr.service;

import com.xiaoniucr.common.vo.PageVo;
import com.xiaoniucr.entity.Services;

import java.util.List;
import java.util.Map;

/**
 * 服务项目服务层
 */
public interface ServicesService {


    /**
     * 服务项目分页
     * @param map
     * @return
     */
    PageVo page(Map map);

    /**
     * 添加服务项目
     * @param services
     * @return
     */
    Integer save(Services services);

    /**
     * 更新服务项目
     * @param services
     * @return
     */
    Integer update(Services services);


    /**
     * 删除服务项目
     * @param id
     * @return
     */
    Integer del(Integer id);



    /**
     * 根据ID查询服务项目
     * @param id
     * @return
     */
    Services selectById(Integer id);




    /**
     * 所有服务项目
     * @return
     */
    List<Services> findAll();


}
