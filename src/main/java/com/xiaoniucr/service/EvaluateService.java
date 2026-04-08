package com.xiaoniucr.service;

import com.xiaoniucr.common.vo.JSONReturn;
import com.xiaoniucr.common.vo.PageVo;
import com.xiaoniucr.entity.Evaluate;

import java.util.Map;

/**
 * 服务评价服务层
 */
public interface EvaluateService {


    /**
     * 专辑评价分页
     * @param map
     * @return
     */
    PageVo page(Map map);

    /**
     * 专辑评价保存
     * @param evaluate
     * @return
     */
    JSONReturn save(Evaluate evaluate);

    /**
     * 专辑评价更新
     * @param evaluate
     * @return
     */
    Integer update(Evaluate evaluate);

    /**
     * 专辑评价删除
     * @param id
     * @return
     */
    JSONReturn del(Integer id);

    /**
     * 根据ID查询
     * @param id
     * @return
     */
    Evaluate selectById(Integer id);
}
