package com.buka.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.buka.dto.MerchantLoginDto;
import com.buka.dto.MerchantRegisterDto;
import com.buka.info.AppInfo;
import com.buka.pojo.Merchant;
import com.buka.result.Result;
import com.buka.service.MerchantService;
import com.buka.util.BeanUtils;
import com.buka.util.SecurityUtils;
import com.buka.vo.MerchantInfoVo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.web.bind.annotation.*;

@RestController
public class MerchantController {
    @Autowired
    private MerchantService merchantService;
    @Autowired
    private SecurityUtils securityUtils;

    @PostMapping("/login")
    public Result login(@RequestBody MerchantLoginDto merchantLoginDto) {
        return merchantService.login(merchantLoginDto);
    }

    @PostMapping("/register")
    public Result register(@RequestBody MerchantRegisterDto merchantRegisterDto) {
        return merchantService.register(merchantRegisterDto);
    }



    @GetMapping("/merchantList")
    public Result getMerchantList() {
        LambdaQueryWrapper<Merchant> merchantLambdaQueryWrapper = new LambdaQueryWrapper<>();
        merchantLambdaQueryWrapper.orderByAsc(Merchant::getApplyStatus);
        return Result.success(merchantService.list(merchantLambdaQueryWrapper));
    }

    // 同意商户注册申请
    @PostMapping("/agreeMerchant")
    public Result agreeMerchant(Long merchantId) {
        LambdaUpdateWrapper<Merchant> merchantLambdaUpdateWrapper = new LambdaUpdateWrapper<>();
        merchantLambdaUpdateWrapper.set(Merchant::getApplyStatus, 1);
        merchantLambdaUpdateWrapper.eq(Merchant::getId, merchantId);
        return merchantService.update(merchantLambdaUpdateWrapper) ? Result.success() : Result.error();
    }

    @Autowired
    private RedisTemplate<String, Object> redisTemplate;

    // 封禁/解封商户
    @PostMapping("/banMerchant/{status}")
    public Result banMerchant(Long merchantId, @PathVariable("status") int status) {
        LambdaUpdateWrapper<Merchant> merchantLambdaUpdateWrapper = new LambdaUpdateWrapper<>();
        merchantLambdaUpdateWrapper.set(Merchant::getStatus, status);
        merchantLambdaUpdateWrapper.eq(Merchant::getId, merchantId);
        if (merchantService.update(merchantLambdaUpdateWrapper)) {
            if (status == 0) {
                redisTemplate.delete(AppInfo.getRedisMerchantKey(merchantId));
            }
            return Result.success();
        }
        return Result.error();
    }

    @GetMapping("/merchant/info")
    public Result getMerchantInfo() {
        Merchant merchant = securityUtils.getCurrentUser();
        return Result.success(BeanUtils.copy(merchant, MerchantInfoVo.class));
    }
//
//    @Autowired
//    private RedisTemplate<String, Object> redisTemplate;
//
//    @PutMapping("/merchant/info")
//    public Result updateMerchantInfo(@RequestBody MerchantInfoVo merchantInfoVo) {
//        Merchant merchant = securityUtils.getCurrentUser();
//        merchant.setMerchantName(merchantInfoVo.getMerchantName());
//        merchant.setAvatar(merchantInfoVo.getAvatar());
//        merchant.setContact(merchantInfoVo.getContact());
//        merchant.setMerchantAddress(merchantInfoVo.getMerchantAddress());
//        merchant.setProvince(merchantInfoVo.getProvince());
//        merchant.setCity(merchantInfoVo.getCity());
//        if (merchantService.updateById(merchant)) {
//            redisTemplate.opsForValue().set(AppInfo.getRedisMerchantKey(merchant.getId()), merchant);
//            return Result.success();
//        }
//        return Result.error();
//    }
//


    //user获取商家信息===========
    @GetMapping("/getMerchantList")
    public Result getMerchantList(String province, String city) {
        LambdaQueryWrapper<Merchant> merchantLambdaQueryWrapper = new LambdaQueryWrapper<>();
        merchantLambdaQueryWrapper.select(Merchant::getId, Merchant::getMerchantName, Merchant::getAvatar);
        merchantLambdaQueryWrapper.eq(Merchant::getApplyStatus, 1);
        merchantLambdaQueryWrapper.eq(Merchant::getStatus, 1);
        merchantLambdaQueryWrapper.eq(Merchant::getProvince, province);
        merchantLambdaQueryWrapper.eq(Merchant::getCity, city);
        return Result.success(merchantService.list(merchantLambdaQueryWrapper));
    }

    @GetMapping("/getMerchantInfo/{id}")
    public Result getMerchantInfo(@PathVariable Long id) {
        LambdaQueryWrapper<Merchant> merchantLambdaQueryWrapper = new LambdaQueryWrapper<>();
        merchantLambdaQueryWrapper.select(Merchant::getId, Merchant::getMerchantName, Merchant::getAvatar, Merchant::getContact, Merchant::getMerchantAddress);
        merchantLambdaQueryWrapper.eq(Merchant::getId, id);
        return Result.success(merchantService.getOne(merchantLambdaQueryWrapper));
    }
//
//    @GetMapping("/getDishList/{merchantId}")
//    public Result getDishAndSetmealList(@PathVariable int merchantId) {
//        return merchantService.getDishAndSetmealList(merchantId);
//    }
//


//===========================



//    @Autowired
//    private FlowService flowService;
//
//    @GetMapping("/merchant/totalIncome")
//    public Result getTotalIncome() {
//        return flowService.getTotalIncome();
//    }
//
//    @GetMapping("/merchant/flowList")
//    public Result getFlowList(int pageNum, @RequestParam(defaultValue = "10") int pageSize) {
//        return flowService.getFlowList(pageNum, pageSize);
//    }
//
//    @GetMapping("/merchant/todayIncome")
//    public Result getTodayIncome() {
//        return flowService.getTodayIncome();
//    }
//
//    @GetMapping("/merchant/monthlyIncome")
//    public Result getMonthlyIncome() {
//        return flowService.getMonthlyIncome();
//    }
//
//    @GetMapping("/merchant/totalFlowCount")
//    public Result getTotalFlowCount() {
//        return flowService.getTotalFlowCount();
//    }
}
