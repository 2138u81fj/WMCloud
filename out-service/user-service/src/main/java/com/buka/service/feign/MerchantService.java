package com.buka.service.feign;

import com.buka.fogin.FeignGlobalInterceptor;
import com.buka.result.Result;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "merchant-service",contextId = "merchantService",
configuration = FeignGlobalInterceptor.class)
public interface MerchantService {

    @GetMapping("/getMerchantList")
    Result getMerchantList(@RequestParam("province") String province, @RequestParam("city") String city);

    @GetMapping("/getMerchantInfo/{id}")
    Result getMerchantInfo(@PathVariable("id") Long id);

}
