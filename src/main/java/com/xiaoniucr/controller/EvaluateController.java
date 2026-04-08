package com.xiaoniucr.controller;

import com.xiaoniucr.common.dto.PageQueryDto;
import com.xiaoniucr.common.vo.JSONReturn;
import com.xiaoniucr.common.vo.PageVo;
import com.xiaoniucr.entity.Evaluate;
import com.xiaoniucr.service.EvaluateService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;


/**
 * 陪诊师评价相关
 */
@RestController
@RequestMapping(value = "/evaluate")
public class EvaluateController {

    @Autowired
    private EvaluateService evaluateService;

    /**
     * 评论分页
     * @param map
     * @return
     */
    @GetMapping
    public JSONReturn page(@RequestParam Map<String,Object> map){
        PageQueryDto queryDto = new PageQueryDto(map);
        PageVo pageVo = evaluateService.page(queryDto);
        return JSONReturn.success(pageVo);
    }

    /**
     * 新增评论
     * @param evaluate
     * @return
     */
    @PostMapping
    public JSONReturn save(@RequestBody Evaluate evaluate){
        return evaluateService.save(evaluate);
    }


    /**
     * 更新
     * @param evaluate
     * @return
     */
    @PutMapping
    public JSONReturn update(@RequestBody Evaluate evaluate){
        Integer rows = evaluateService.update(evaluate);
        return rows  > 0 ? JSONReturn.success("保存成功！") : JSONReturn.failed("操作失败！");
    }



    /**
     * 删除评论
     * @param id
     * @return
     */
    @DeleteMapping(value = "/{id}")
    public JSONReturn delete(@PathVariable(value = "id")Integer id){
        return evaluateService.del(id);
    }


}
