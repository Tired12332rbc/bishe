package com.xiaoniucr.controller;

import com.xiaoniucr.common.dto.PageQueryDto;
import com.xiaoniucr.common.vo.JSONReturn;
import com.xiaoniucr.common.vo.PageVo;
import com.xiaoniucr.entity.Collect;
import com.xiaoniucr.service.CollectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;


/**
 * 陪诊师收藏相关
 */
@RestController
@RequestMapping(value = "/collect")
public class CollectController {

    @Autowired
    private CollectService collectService;

    /**
     * 收藏分页
     * @param map
     * @return
     */
    @GetMapping
    public JSONReturn page(@RequestParam Map<String,Object> map){
        PageQueryDto queryDto = new PageQueryDto(map);
        PageVo pageVo = collectService.page(queryDto);
        return JSONReturn.success(pageVo);
    }




    /**
     * 新增收藏
     * @param collect
     * @return
     */
    @PostMapping
    public JSONReturn save(@RequestBody Collect collect){
        return collectService.save(collect);
    }


    /**
     * 更新
     * @param collect
     * @return
     */
    @PutMapping
    public JSONReturn update(@RequestBody Collect collect){
        Integer rows = collectService.update(collect);
        return rows > 0 ? JSONReturn.success("更新成功！") : JSONReturn.failed("操作失败！");
    }


    /**
     * 删除收藏
     * @param id
     * @return
     */
    @DeleteMapping(value = "/{id}")
    public JSONReturn delete(@PathVariable(value = "id")Integer id){
        Integer rows = collectService.del(id);
        return rows  > 0 ? JSONReturn.success("删除成功！") : JSONReturn.failed("操作失败！");
    }




}
