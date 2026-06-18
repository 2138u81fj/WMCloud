package com.buka.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.buka.dto.AddDishDto;
import com.buka.dto.AddStockDto;
import com.buka.http.HttpCode;
import com.buka.pojo.Dish;
import com.buka.pojo.Merchant;
import com.buka.result.Result;
import com.buka.service.DishService;
import com.buka.mapper.DishMapper;
import com.buka.service.feign.StockService;
import com.buka.util.SecurityUtils;
import io.seata.spring.annotation.GlobalTransactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
* @author Lenovo
* @description 针对表【t_dish(菜品表)】的数据库操作Service实现
* @createDate 2025-10-26 15:03:07
*/
@Service
public class DishServiceImpl extends ServiceImpl<DishMapper, Dish>
    implements DishService{
    @Autowired
    private SecurityUtils securityUtils;

    @Autowired
    private StockService stockService;


    @GlobalTransactional
    @Override
    public Result addDish(AddDishDto dishDto) {
        Merchant merchant = securityUtils.getCurrentUser();
        Dish dish = new Dish();
        dish.setDishName(dishDto.getDishName());
        dish.setDishImg(dishDto.getDishImg());
        dish.setPrice(dishDto.getPrice());
        dish.setMerchantId(merchant.getId());
        dish.setStatus(dishDto.getStatus());
        dish.setIsLimit(dishDto.getIsLimit());
        if(save(dish)){
            AddStockDto addStockDto = new AddStockDto();
            addStockDto.setDishId(dish.getId());
            addStockDto.setTotalStock(dishDto.getStock());
            Result result = stockService.addStock(addStockDto);
            if (result.getCode()== HttpCode.SUCCESS.getCode()){
                System.out.println(7777);
                return Result.success();
            }else {
                System.out.println(8888);
                //回滚数据
                throw new RuntimeException("添加库存失败");
            }
        }else{
            System.out.println(999999);
            return Result.error();
        }
    }
}




