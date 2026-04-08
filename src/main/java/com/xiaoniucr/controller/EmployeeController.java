package com.xiaoniucr.controller;

import com.xiaoniucr.common.dto.PageQueryDto;
import com.xiaoniucr.common.vo.JSONReturn;
import com.xiaoniucr.common.vo.PageVo;
import com.xiaoniucr.controller.base.BaseController;
import com.xiaoniucr.entity.Employee;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;


/**
 * 陪诊人员相关
 */
@RestController
@RequestMapping(value = "/employee")
public class EmployeeController extends BaseController {

    /**
     * 陪诊人员分页
     * @param map
     * @return
     */
    @GetMapping
    JSONReturn page(@RequestParam Map<String,Object> map){
        PageQueryDto queryDto = new PageQueryDto(map);
        PageVo pageVo = employeeService.page(queryDto);
        return JSONReturn.success(pageVo);
    }


    /**
     * 根据ID查询记录
     * @param id
     * @return
     */
    @GetMapping(value = "/{id}")
    public JSONReturn selectById(@PathVariable(value = "id")Integer id){
        Employee employee = employeeService.selectById(id);
        return JSONReturn.success(employee);
    }



    /**
     * 添加陪诊人员
     * @param employee
     * @return
     */
    @PostMapping
    public JSONReturn save(@RequestBody Employee employee){
        return employeeService.save(employee);
    }


    /**
     * 更新陪诊人员
     * @param employee
     * @return
     */
    @PutMapping
    public JSONReturn update(@RequestBody Employee employee){
        return employeeService.update(employee);
    }


    /**
     * 删除陪诊人员
     * @param id
     * @return
     */
    @DeleteMapping(value = "/{id}")
    public JSONReturn delete(@PathVariable(value = "id")Integer id){
        Integer rows = employeeService.del(id);
        return rows  > 0 ? JSONReturn.success("删除成功！") : JSONReturn.failed("操作失败！");
    }


    /**
     * 评分排行
     * @param limit
     * @return
     */
    @GetMapping(value = "/score/{limit}")
    JSONReturn scoreTop(@PathVariable(value = "limit")Integer limit){
        List<Employee> all = employeeService.findScoreTopList(limit);
        return JSONReturn.success(all);
    }



    /**
     * 服务量排行
     * @param limit
     * @return
     */
    @GetMapping(value = "/order/{limit}")
    JSONReturn orderTop(@PathVariable(value = "limit")Integer limit){
        List<Employee> all = employeeService.findOrderTopList(limit);
        return JSONReturn.success(all);
    }


}
