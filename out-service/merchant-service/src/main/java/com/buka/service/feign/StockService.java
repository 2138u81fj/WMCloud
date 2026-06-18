package com.buka.service.feign;


import com.buka.dto.AddStockDto;
import com.buka.fogin.FeignGlobalInterceptor;
import com.buka.result.Result;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "stock-service",contextId = "stockService"
        ,configuration = FeignGlobalInterceptor.class)
public interface StockService {
    @PostMapping("/addStock")
    Result addStock(@RequestBody AddStockDto addStockDto);
}
