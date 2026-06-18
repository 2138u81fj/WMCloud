package com.buka.service;

import com.buka.dto.AddStockDto;
import com.buka.pojo.Stock;
import com.baomidou.mybatisplus.extension.service.IService;
import com.buka.result.Result;

/**
* @author Lenovo
* @description 针对表【t_stock】的数据库操作Service
* @createDate 2025-10-27 12:33:13
*/
public interface StockService extends IService<Stock> {

    Result addStock(AddStockDto addStockDto);
}
