package com.buka.service.fogin;


import com.buka.fogin.FeignGlobalInterceptor;
import com.buka.result.Result;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "merchant-service",contextId = "merchantService"
        ,configuration = FeignGlobalInterceptor.class)
public interface MerchantService {
    @GetMapping("/merchantList")
    Result getMerchantList();

    @PostMapping("/agreeMerchant")
    Result agreeMerchant(@RequestParam("merchantId") Long merchantId);

    @PostMapping("/banMerchant/{status}")
     Result banMerchant(Long merchantId, @PathVariable("status") int status);
}
