package com.xiaoniucr.controller;

import com.xiaoniucr.common.dto.PageQueryDto;
import com.xiaoniucr.common.vo.JSONReturn;
import com.xiaoniucr.common.vo.PageVo;
import com.xiaoniucr.controller.base.BaseController;
import com.xiaoniucr.entity.Services;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;


/**
 * 服务项目相关
 */
@RestController
@RequestMapping(value = "/services")
public class ServicesController extends BaseController {

    /**
     * 服务项目分页
     *
     * @param map
     * @return
     */
    @GetMapping
    JSONReturn page(@RequestParam Map<String, Object> map) {
        PageQueryDto queryDto = new PageQueryDto(map);
        PageVo pageVo = servicesService.page(queryDto);
        return JSONReturn.success(pageVo);
    }

    /**
     * 新增服务项目
     *
     * @param services
     * @return
     */
    @PostMapping
    public JSONReturn save(@RequestBody Services services) {
        Integer rows = servicesService.save(services);
        return rows > 0 ? JSONReturn.success("保存成功！") : JSONReturn.failed("操作失败！");
    }


    /**
     * 更新
     *
     * @param services
     * @return
     */
    @PutMapping
    public JSONReturn update(@RequestBody Services services) {
        Integer rows = servicesService.update(services);
        return rows > 0 ? JSONReturn.success("更新成功！") : JSONReturn.failed("操作失败！");
    }


    /**
     * 删除服务项目
     *
     * @param id
     * @return
     */
    @DeleteMapping(value = "/{id}")
    public JSONReturn delete(@PathVariable(value = "id") Integer id) {
        Integer rows = servicesService.del(id);
        return rows > 0 ? JSONReturn.success("删除成功！") : JSONReturn.failed("操作失败！");
    }


    /**
     * 所有服务项目
     *
     * @param map
     * @return
     */
    @GetMapping(value = "/all")
    JSONReturn all(@RequestParam Map<String, Object> map) {
        List<Services> all = servicesService.findAll();
        return JSONReturn.success(all);
    }

}
