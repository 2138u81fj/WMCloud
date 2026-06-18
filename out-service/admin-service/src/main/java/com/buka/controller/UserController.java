//package com.buka.controller;
//
//import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
//import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
//import com.buka.info.AppInfo;
//import com.buka.pojo.User;
//import com.buka.result.Result;
//import com.buka.service.AdminService;
//import com.buka.service.UserService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.data.redis.core.RedisTemplate;
//import org.springframework.web.bind.annotation.*;
//
//@RestController
//@RequestMapping("/user")
//public class UserController {
//
//    @Autowired
//    private UserService userService;
//    @Autowired
//    private RedisTemplate<String, Object> redisTemplate;
//
//    @GetMapping("/list")
//    public Result list() {
//        LambdaQueryWrapper<User> userLambdaQueryWrapper = new LambdaQueryWrapper<>();
//        userLambdaQueryWrapper.select(User::getId, User::getUsername, User::getAvatar, User::getNickname, User::getStatus, User::getCreateTime);
//        return Result.success(userService.list(userLambdaQueryWrapper));
//    }
//
//    @PutMapping("/updateStatus/{userId}/{status}")
//    public Result updateStatus(@PathVariable int userId, @PathVariable int status) {
//        LambdaUpdateWrapper<User> updateWrapper = new LambdaUpdateWrapper<>();
//        updateWrapper.set(User::getStatus, status);
//        updateWrapper.eq(User::getId, userId);
//        if (userService.update(updateWrapper)) {
//            if (status == 2) {
//                redisTemplate.delete(AppInfo.getRedisUserKey(userId));
//            }
//            return Result.success();
//        }
//        return Result.error();
//    }
//
//    @Autowired
//    private AdminService adminService;
//
//    // 新增用户数量
//    @GetMapping("/userCount")
//    public Result userCount() {
//        return adminService.todayUserCount();
//    }
//
//
//    @GetMapping("/todayMerchantCount")
//    public Result todayMerchantCount() {
//        return adminService.todayMerchantCount();
//    }
//}
