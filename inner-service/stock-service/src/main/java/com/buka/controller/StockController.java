package com.buka.controller;

import com.buka.dto.AddStockDto;
import com.buka.result.Result;
import com.buka.service.StockService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StockController {
    @Autowired
    private StockService stockService;

    @PostMapping("/addStock")
    public Result addStock(@RequestBody AddStockDto addStockDto) {
        return stockService.addStock(addStockDto);
    }
}
