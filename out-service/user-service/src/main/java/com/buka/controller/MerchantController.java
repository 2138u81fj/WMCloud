package com.buka.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.buka.result.Result;
import com.buka.service.feign.MerchantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MerchantController {
    @Autowired
    private MerchantService merchantService;

    @GetMapping("/getMerchantList")
    public Result getMerchantList(String province, String city) {
        return merchantService.getMerchantList(province, city);
    }

    @GetMapping("/getMerchantInfo/{id}")
    public Result getMerchantInfo(@PathVariable Long id) {
        return merchantService.getMerchantInfo(id);
    }

//    @GetMapping("/getDishList/{merchantId}")
//    public Result getDishAndSetmealList(@PathVariable int merchantId) {
//        return merchantService.getDishAndSetmealList(merchantId);
//    }
}
