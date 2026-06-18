//package com.buka.controller;
//
//import com.alipay.api.AlipayApiException;
//import com.buka.result.Result;
//import com.buka.service.AdminService;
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
//        return orderService.adminOrderList(pageNum, pageSize);
//    }
//
//    // 同意退款
//    @PostMapping("/agreeRefund/{orderId}")
//    public Result agreeRefund(@PathVariable int orderId) throws AlipayApiException {
//        return orderService.agreeRefund(orderId);
//    }
//
//    @Autowired
//    private AdminService adminOrderService;
//
//    @GetMapping("/todayIncome")
//    public Result todayIncome() {
//        return adminOrderService.todayIncome();
//    }
//
//    @GetMapping("/todayOrderCount")
//    public Result todayOrderCount() {
//        return adminOrderService.todayOrderCount();
//    }
//
//    @GetMapping("/totalIncome")
//    public Result totalIncome() {
//        return adminOrderService.totalIncome();
//    }
//
//    @GetMapping("/monthIncome")
//    public Result monthIncome() {
//        return adminOrderService.monthIncome();
//    }
//
//
//    @GetMapping("/weekIncome")
//    public Result weekIncome() {
//        return adminOrderService.weekIncome();
//    }
//
//    @GetMapping("/averageDailyIncome")
//    public Result averageDailyIncome() {
//        return adminOrderService.averageDailyIncome();
//    }
//
//    @GetMapping("/totalExpense")
//    public Result totalExpense() {
//        return adminOrderService.totalExpense();
//    }
//}
