package com.buka.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.buka.dto.AddStockDto;
import com.buka.pojo.Stock;
import com.buka.result.Result;
import com.buka.service.StockService;
import com.buka.mapper.StockMapper;
import io.seata.spring.annotation.GlobalTransactional;
import org.springframework.stereotype.Service;

/**
* @author Lenovo
* @description 针对表【t_stock】的数据库操作Service实现
* @createDate 2025-10-27 12:33:13
*/
@Service
public class StockServiceImpl extends ServiceImpl<StockMapper, Stock>
    implements StockService{

    @GlobalTransactional
    @Override
    public Result addStock(AddStockDto addStockDto) {
        Stock stock = new Stock();
        stock.setDishId(addStockDto.getDishId());
        stock.setTotalStock(addStockDto.getTotalStock());
        stock.setLockStock(0);
        stock.setNowStock(addStockDto.getTotalStock());
        return save(stock) ? Result.success() : Result.error();
    }
}




