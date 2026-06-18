package com.buka.service;

import com.buka.dto.AddDishDto;
import com.buka.pojo.Dish;
import com.baomidou.mybatisplus.extension.service.IService;
import com.buka.result.Result;

/**
* @author Lenovo
* @description 针对表【t_dish(菜品表)】的数据库操作Service
* @createDate 2025-10-26 15:03:07
*/
public interface DishService extends IService<Dish> {

    Result addDish(AddDishDto dishDto);
}
