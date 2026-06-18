package com.buka.controller;

import com.buka.dto.RiderLoginDto;
import com.buka.dto.RiderRegisterDto;
import com.buka.pojo.Rider;
import com.buka.result.Result;
import com.buka.service.RiderService;
import com.buka.util.BeanUtils;
import com.buka.util.SecurityUtils;
import com.buka.vo.RiderVo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RiderController {
    @Autowired
    private RiderService riderService;

    @PostMapping("/login")
    public Result login(@RequestBody RiderLoginDto riderLoginDto) {
        return riderService.login(riderLoginDto);
    }

    @PostMapping("/register")
    public Result register(@RequestBody RiderRegisterDto riderRegisterDto) {
        return riderService.register(riderRegisterDto);
    }

    @Autowired
    private SecurityUtils securityUtils;

    @GetMapping("/info")
    public Result info() {
        Rider rider = securityUtils.getCurrentUser();
        return Result.success(BeanUtils.copy(rider, RiderVo.class));
    }
}
