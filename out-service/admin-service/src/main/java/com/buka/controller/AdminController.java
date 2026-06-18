package com.buka.controller;

import com.alibaba.nacos.shaded.org.checkerframework.checker.units.qual.A;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.buka.dto.PlatformLoginDto;
import com.buka.result.Result;
import com.buka.service.PlatformService;
import com.buka.service.fogin.MerchantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.web.bind.annotation.*;

@RestController
public class AdminController {

    @Autowired
    private PlatformService platformService;
    @Autowired
    private MerchantService merchantService;
//    @Autowired
//    private RedisTemplate<String, Object> redisTemplate;

    @PostMapping("/login")
    public Result login(@RequestBody PlatformLoginDto platformLoginDto) {
        return platformService.login(platformLoginDto);
    }

    @GetMapping("/merchantList")
    public Result getMerchantList() {
        return merchantService.getMerchantList();
    }

    @PostMapping("/agreeMerchant")
    public Result agreeMerchant(Long merchantId) {
        return merchantService.agreeMerchant(merchantId);
    }

    // 封禁/解封商户
    @PostMapping("/banMerchant/{status}")
    public Result banMerchant(Long merchantId, @PathVariable("status") int status) {
        return merchantService.banMerchant(merchantId, status);
    }
}