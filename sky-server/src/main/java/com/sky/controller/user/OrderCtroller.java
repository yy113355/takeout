package com.sky.controller.user;


import com.alibaba.fastjson.JSON;
import com.sky.dto.OrdersPaymentDTO;
import com.sky.dto.OrdersSubmitDTO;
import com.sky.result.Result;
import com.sky.service.OrderService;
import com.sky.vo.OrderSubmitVO;
import com.sky.vo.OrderVO;
import com.sky.websocket.WebSocketServer;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;

@RestController("userOrderController")
@Slf4j
@RequestMapping("/user/order")
public class OrderCtroller {
    @Autowired
    private OrderService orderService;
    @Autowired
    private WebSocketServer webSocketServer;



    @PostMapping("/submit")
    public Result<OrderSubmitVO> submit(@RequestBody OrdersSubmitDTO ordersSubmitDTO){
        OrderSubmitVO orderSubmitVO= orderService.submitOrder(ordersSubmitDTO);


        return Result.success(orderSubmitVO);
    }

    @PutMapping("/payment")
    public Result payment(@RequestBody OrdersPaymentDTO ordersPaymentDTO){
        HashMap map = new HashMap();
        map.put("type",1);
        map.put("orderId",0);
        map.put("content","订单号"+ordersPaymentDTO.getOrderNumber());
        String s = JSON.toJSONString(map);
        webSocketServer.sendToAllClient(s);

        return Result.success();
    }


    @GetMapping("/reminder/{id}")
    public Result reminnder(@PathVariable("id") Long id){


        orderService.reminder(id);

        return Result.success();
    }



}
