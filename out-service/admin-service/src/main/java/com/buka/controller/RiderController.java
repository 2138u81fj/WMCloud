//package com.buka.controller;
//
//import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
//import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
//import com.buka.info.AppInfo;
//import com.buka.pojo.Rider;
//import com.buka.result.Result;
//import com.buka.service.RiderService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.data.redis.core.RedisTemplate;
//import org.springframework.web.bind.annotation.*;
//
//@RestController
//@RequestMapping("/rider")
//public class RiderController {
//    @Autowired
//    private RiderService riderService;
//    @Autowired
//    private RedisTemplate<String, Object> redisTemplate;
//
//    @GetMapping("/list")
//    public Result riderList() {
//        LambdaQueryWrapper<Rider> riderLambdaQueryWrapper = new LambdaQueryWrapper<>();
//        riderLambdaQueryWrapper.select(Rider::getId, Rider::getUsername, Rider::getTrueName, Rider::getPhone, Rider::getStatus, Rider::getApplyStatus);
//        riderLambdaQueryWrapper.orderByAsc(Rider::getCreateTime);
//        return Result.success(riderService.list(riderLambdaQueryWrapper));
//    }
//
//    @PostMapping("/agreeRider")
//    public Result agreeRider(int riderId) {
//        LambdaUpdateWrapper<Rider> riderLambdaUpdateWrapper = new LambdaUpdateWrapper<>();
//        riderLambdaUpdateWrapper.set(Rider::getApplyStatus, 1);
//        riderLambdaUpdateWrapper.eq(Rider::getId, riderId);
//        return riderService.update(riderLambdaUpdateWrapper) ? Result.success() : Result.error();
//    }
//
//
//    @PostMapping("/banRider/{status}")
//    public Result banMerchant(int riderId, @PathVariable("status") int status) {
//        LambdaUpdateWrapper<Rider> riderLambdaUpdateWrapper = new LambdaUpdateWrapper<>();
//        riderLambdaUpdateWrapper.set(Rider::getStatus, status);
//        riderLambdaUpdateWrapper.eq(Rider::getId, riderId);
//        if (riderService.update(riderLambdaUpdateWrapper)) {
//            if (status == 0) {
//                redisTemplate.delete(AppInfo.getRedisRiderKey(riderId));
//            }
//            return Result.success();
//        }
//        return Result.error();
//    }
//}
