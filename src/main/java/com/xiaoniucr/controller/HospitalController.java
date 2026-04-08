package com.xiaoniucr.controller;

import com.xiaoniucr.common.dto.PageQueryDto;
import com.xiaoniucr.common.vo.JSONReturn;
import com.xiaoniucr.common.vo.PageVo;
import com.xiaoniucr.controller.base.BaseController;
import com.xiaoniucr.entity.Hospital;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;


/**
 * 医院相关
 */
@RestController
@RequestMapping(value = "/hospital")
public class HospitalController extends BaseController {

    /**
     * 医院分页
     *
     * @param map
     * @return
     */
    @GetMapping
    JSONReturn page(@RequestParam Map<String, Object> map) {
        PageQueryDto queryDto = new PageQueryDto(map);
        PageVo pageVo = hospitalService.page(queryDto);
        return JSONReturn.success(pageVo);
    }

    /**
     * 新增医院
     *
     * @param hospital
     * @return
     */
    @PostMapping
    public JSONReturn save(@RequestBody Hospital hospital) {
        Integer rows = hospitalService.save(hospital);
        return rows > 0 ? JSONReturn.success("保存成功！") : JSONReturn.failed("操作失败！");
    }


    /**
     * 更新
     *
     * @param hospital
     * @return
     */
    @PutMapping
    public JSONReturn update(@RequestBody Hospital hospital) {
        Integer rows = hospitalService.update(hospital);
        return rows > 0 ? JSONReturn.success("更新成功！") : JSONReturn.failed("操作失败！");
    }


    /**
     * 文章详情
     * @param id
     * @return
     */
    @GetMapping(value = "/{id}")
    JSONReturn get(@PathVariable(value = "id")Integer id){
        Hospital hospital = hospitalService.selectById(id);
        return JSONReturn.success(hospital);
    }



    /**
     * 删除医院
     *
     * @param id
     * @return
     */
    @DeleteMapping(value = "/{id}")
    public JSONReturn delete(@PathVariable(value = "id") Integer id) {
        Integer rows = hospitalService.del(id);
        return rows > 0 ? JSONReturn.success("删除成功！") : JSONReturn.failed("操作失败！");
    }




    /**
     * 所有医院
     *
     * @param map
     * @return
     */
    @GetMapping(value = "/all")
    JSONReturn all(@RequestParam Map<String, Object> map) {
        List<Hospital> all = hospitalService.findAll();
        return JSONReturn.success(all);
    }

}
