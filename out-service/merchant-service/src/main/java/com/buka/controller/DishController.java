package com.buka.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.buka.dto.AddDishDto;
import com.buka.http.HttpCode;
import com.buka.pojo.Dish;
import com.buka.pojo.Merchant;
import com.buka.pojo.SetmealDish;
import com.buka.result.Result;
import com.buka.result.ResultPage;
import com.buka.security.MerchantUserDetails;
import com.buka.service.DishService;
import com.buka.service.SetmealDishService;
import com.buka.util.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/dish")
public class DishController {
    @Autowired
    private DishService dishService;
    @Autowired
    private SetmealDishService setmealDishService;

    // 添加菜品
    @PostMapping("/add")
    public Result addDish(@RequestBody AddDishDto dishDto) {
        return dishService.addDish(dishDto);
    }

    // 获取菜品列表
    @GetMapping("/list")
    public Result getDishList(@RequestParam(defaultValue = "1") int pageNum, @RequestParam(defaultValue = "10") int pageSize) {
        MerchantUserDetails merchantUserDetails = (MerchantUserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        Merchant merchant = merchantUserDetails.getUser();
        LambdaQueryWrapper<Dish> dishLambdaQueryWrapper = new LambdaQueryWrapper<>();
        dishLambdaQueryWrapper.eq(Dish::getMerchantId, merchant.getId());
        Page<Dish> dishPage = dishService.page(new Page<>(pageNum, pageSize), dishLambdaQueryWrapper);
        ResultPage resultPage = new ResultPage(pageNum, pageSize, dishPage.getTotal(), dishPage.getRecords());
        return Result.success(resultPage);
    }

    @GetMapping("/getDishListByStatus")
    public Result getDishListByStatus() {
        MerchantUserDetails merchantUserDetails = (MerchantUserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        Merchant merchant = merchantUserDetails.getUser();
        LambdaQueryWrapper<Dish> dishLambdaQueryWrapper = new LambdaQueryWrapper<>();
        dishLambdaQueryWrapper.eq(Dish::getMerchantId, merchant.getId());
        return Result.success(dishService.list(dishLambdaQueryWrapper));
    }

    @GetMapping("/get/{id}")
    public Result getDish(@PathVariable("id") int dishId) {
        return Result.success(dishService.getById(dishId));
    }

    // 保存修改菜品
    @PutMapping("/update/{id}")
    public Result updateDish(@PathVariable("id") Long dishId, @RequestBody AddDishDto dishDto) {
        Dish dish = BeanUtils.copy(dishDto, Dish.class);
        dish.setId(dishId);
        return dishService.updateById(dish) ? Result.success() : Result.error();
    }

    @DeleteMapping("/delete/{id}")
    public Result deleteDish(@PathVariable("id") int dishId) {
        LambdaQueryWrapper<SetmealDish> setmealDishLambdaQueryWrapper = new LambdaQueryWrapper<>();
        setmealDishLambdaQueryWrapper.eq(SetmealDish::getDishId, dishId);
        if (setmealDishService.count(setmealDishLambdaQueryWrapper) > 0) {
            return Result.error(HttpCode.DISH_USING);
        }
        return dishService.removeById(dishId) ? Result.success() : Result.error();
    }
}
