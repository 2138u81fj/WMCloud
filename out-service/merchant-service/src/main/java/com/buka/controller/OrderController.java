//package com.buka.controller;
//
//import com.alipay.api.AlipayApiException;
//import com.buka.result.Result;
//import com.buka.service.OrderService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.annotation.*;
//
//@RestController
//@RequestMapping("/order")
//public class OrderController {
//
//    @Autowired
//    private OrderService orderService;
//
//    @GetMapping("/list")
//    public Result list(@RequestParam(required = false) Integer status, @RequestParam(required = false) String orderNum, @RequestParam(defaultValue = "1") int pageNum, @RequestParam(defaultValue = "10") int pageSize) {
//        return orderService.merchantOrderList(pageNum, pageSize, status, orderNum);
//    }
//
//    // 同意退款
//    @PostMapping("/agreeRefund/{orderId}")
//    public Result agreeRefund(@PathVariable int orderId) throws AlipayApiException {
//        return orderService.agreeRefund(orderId);
//    }
//}
