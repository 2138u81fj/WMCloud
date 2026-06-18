//package com.buka.controller;
//
//import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
//import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
//import com.buka.dto.AddSetmealDto;
//import com.buka.pojo.Merchant;
//import com.buka.pojo.Setmeal;
//import com.buka.result.Result;
//import com.buka.result.ResultPage;
//import com.buka.security.MerchantUserDetails;
//import com.buka.service.SetmealService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.security.core.context.SecurityContextHolder;
//import org.springframework.web.bind.annotation.*;
//
//@RestController
//@RequestMapping("/setmeal")
//public class SetmealController {
//
//    @Autowired
//    private SetmealService setmealService;
//
//    @PostMapping("/add")
//    public Result addSetmeal(@RequestBody AddSetmealDto setmealDto) {
//        return setmealService.addSetmeal(setmealDto);
//    }
//
//    @GetMapping("/list")
//    public Result getSetmealList(@RequestParam(defaultValue = "1") int pageNum, @RequestParam(defaultValue = "10") int pageSize) {
//        Merchant merchant = ((MerchantUserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal()).getUser();
//        Page<Setmeal> setmealPage = setmealService.page(new Page<>(pageNum, pageSize), new LambdaQueryWrapper<Setmeal>().eq(Setmeal::getMerchantId, merchant.getId()));
//        return Result.success(new ResultPage(pageNum, pageSize, setmealPage.getTotal(), setmealPage.getRecords()));
//    }
//
//    @GetMapping("/{id}")
//    public Result getSetmeal(@PathVariable Integer id) {
//        return setmealService.getSetmealById(id);
//    }
//
//    @PutMapping("/update/{id}")
//    public Result updateSetmeal(@PathVariable("id") int setmealId, @RequestBody AddSetmealDto setmealDto) {
//        return setmealService.updateSetmeal(setmealId, setmealDto);
//    }
//
//    @DeleteMapping("/delete/{id}")
//    public Result deleteSetmeal(@PathVariable("id") int setmealId) {
//        return setmealService.deleteSetmeal(setmealId);
//    }
//}
