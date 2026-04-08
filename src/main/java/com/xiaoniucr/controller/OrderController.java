package com.xiaoniucr.controller;

import com.xiaoniucr.common.dto.PageQueryDto;
import com.xiaoniucr.common.vo.JSONReturn;
import com.xiaoniucr.common.vo.PageVo;
import com.xiaoniucr.controller.base.BaseController;
import com.xiaoniucr.entity.Order;
import org.springframework.web.bind.annotation.*;

import java.util.Map;


/**
 * 预约订单相关
 */
@RestController
@RequestMapping(value = "/order")
public class OrderController extends BaseController {

    /**
     * 预约订单分页
     * @param map
     * @return
     */
    @GetMapping
    JSONReturn page(@RequestParam Map<String,Object> map){
        PageQueryDto queryDto = new PageQueryDto(map);
        PageVo pageVo = orderService.page(queryDto);
        return JSONReturn.success(pageVo);
    }





    /**
     * 新增预约订单
     * @param order
     * @return
     */
    @PostMapping
    public JSONReturn save(@RequestBody Order order){
        return orderService.save(order);
    }


    /**
     * 更新
     * @param order
     * @return
     */
    @PutMapping
    public JSONReturn update(@RequestBody Order order){
        return orderService.update(order);
    }


    /**
     * 删除预约订单
     * @param id
     * @return
     */
    @GetMapping(value = "/{id}")
    public JSONReturn get(@PathVariable(value = "id")Integer id){
        Order order = orderService.selectById(id);
        return JSONReturn.success("查询成功！",order);
    }



    /**
     * 删除预约订单
     * @param id
     * @return
     */
    @DeleteMapping(value = "/{id}")
    public JSONReturn delete(@PathVariable(value = "id")Integer id){
        Integer rows = orderService.del(id);
        return rows  > 0 ? JSONReturn.success("删除成功！") : JSONReturn.failed("操作失败！");
    }

    /**
     * 接单
     * @param order
     * @return
     */
    @PutMapping(value = "/receive")
    public JSONReturn receive(@RequestBody Order order){
        return orderService.receive(order);
    }

    /**
     * 订单完成
     * @param order
     * @return
     */
    @PutMapping(value = "/finish")
    public JSONReturn finish(@RequestBody Order order){
        return orderService.finish(order.getId());
    }

    /**
     * 完成
     * @param order
     * @return
     */
    @PutMapping(value = "/pay")
    public JSONReturn pay(@RequestBody Order order){
        return orderService.pay(order.getId());
    }


    /**
     * 订单取消
     * @param order
     * @return
     */
    @PutMapping(value = "/cancel")
    public JSONReturn cancel(@RequestBody Order order){
        return orderService.cancel(order);
    }

}
