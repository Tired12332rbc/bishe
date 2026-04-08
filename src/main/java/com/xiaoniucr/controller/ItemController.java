package com.xiaoniucr.controller;

import com.xiaoniucr.common.dto.ItemDto;
import com.xiaoniucr.common.dto.PageQueryDto;
import com.xiaoniucr.common.vo.JSONReturn;
import com.xiaoniucr.common.vo.PageVo;
import com.xiaoniucr.controller.base.BaseController;
import com.xiaoniucr.entity.Item;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;


/**
 * 订单服务明细相关
 */
@RestController
@RequestMapping(value = "/item")
public class ItemController extends BaseController {

    /**
     * 订单服务明细分页
     * @param map
     * @return
     */
    @GetMapping
    JSONReturn page(@RequestParam Map<String,Object> map){
        PageQueryDto queryDto = new PageQueryDto(map);
        PageVo pageVo = itemService.page(queryDto);
        return JSONReturn.success(pageVo);
    }

    /**
     * 新增订单服务明细
     * @param itemDto
     * @return
     */
    @PostMapping
    public JSONReturn save(@RequestBody ItemDto itemDto){
        return itemService.save(itemDto);
    }




    /**
     * 删除订单服务明细
     * @param id
     * @return
     */
    @DeleteMapping(value = "/{id}")
    public JSONReturn delete(@PathVariable(value = "id")Integer id){
        Integer rows = itemService.del(id);
        return rows  > 0 ? JSONReturn.success("删除成功！") : JSONReturn.failed("操作失败！");
    }



    /**
     * 订单下服务明细
     * @param orderId
     * @return
     */
    @GetMapping(value = "/all/{orderId}")
    JSONReturn findOrderItem(@PathVariable(value = "orderId")Integer orderId){
        List<Item> all = itemService.findOrderItem(orderId);
        return JSONReturn.success(all);
    }
}
