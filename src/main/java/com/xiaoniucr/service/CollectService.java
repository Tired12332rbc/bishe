package com.xiaoniucr.service;

import com.xiaoniucr.common.vo.JSONReturn;
import com.xiaoniucr.common.vo.PageVo;
import com.xiaoniucr.entity.Collect;

import java.util.Map;

/**
 * 案例收藏服务类
 */
public interface CollectService {


    /**
     * 案例收藏分页
     * @param map
     * @return
     */
    PageVo page(Map map);

    /**
     * 添加案例收藏
     * @param collect
     * @return
     */
    JSONReturn save(Collect collect);

    /**
     * 更新案例收藏
     * @param collect
     * @return
     */
    Integer update(Collect collect);


    /**
     * 删除案例收藏
     * @param id
     * @return
     */
    Integer del(Integer id);



    /**
     * 根据ID查询案例收藏
     * @param id
     * @return
     */
    Collect selectById(Integer id);
}
