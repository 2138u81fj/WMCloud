package com.buka.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.buka.dto.AddressDto;
import com.buka.pojo.User;
import com.buka.result.Result;
import com.buka.security.MyUserDetails;
import com.buka.service.AddressService;
import com.buka.service.UserService;
import org.apache.ibatis.annotations.Delete;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/address")
public class AddressController {
    @Autowired
    private AddressService addressService;
    @Autowired
    private UserService userService;

    @PostMapping("/add")
    public Result addAddress(@RequestBody AddressDto addressDto) {
        return addressService.addAddress(addressDto);
    }

    @GetMapping("/list")
    public Result list() {
        return addressService.getAddressList();
    }


    @PostMapping("/settingDefault/{id}")
    public Result settingDefault(@PathVariable Long id) {
        User user = ((MyUserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal()).getUser();
        LambdaUpdateWrapper<User> userLambdaQueryWrapper = new LambdaUpdateWrapper<>();
        userLambdaQueryWrapper.eq(User::getId, user.getId());
        userLambdaQueryWrapper.set(User::getAddressId, id);
        return userService.update(userLambdaQueryWrapper) ? Result.success() : Result.error();
    }

    @DeleteMapping("/delete/{id}")
    public Result delete(@PathVariable int id) {
        return addressService.removeById(id) ? Result.success() : Result.error();
    }
}
