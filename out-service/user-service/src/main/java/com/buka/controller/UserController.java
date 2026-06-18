package com.buka.controller;

import com.buka.dto.UserInfoDto;
import com.buka.dto.UserLoginDto;
import com.buka.dto.UserRegisterDto;
import com.buka.http.HttpCode;
import com.buka.info.AppInfo;
import com.buka.pojo.User;
import com.buka.result.Result;
import com.buka.service.UserService;
import com.buka.util.BeanUtils;
import com.buka.util.SecurityUtils;
import com.buka.vo.UserVo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
public class UserController {
    @Autowired
    private UserService userService;
    @Autowired
    private RedisTemplate<String, Object> redisTemplate;
    @Autowired
    private SecurityUtils securityUtils;

    @PostMapping("/login")
    public Result login(@RequestBody UserLoginDto userLoginDto) {
        return userService.login(userLoginDto);
    }

    @PostMapping("/register")
    public Result register(@RequestBody UserRegisterDto userRegisterDto) {
        return userService.register(userRegisterDto);
    }

    @GetMapping("/getUserInfo")
    public Result getUserInfo() {
        User user = securityUtils.getCurrentUser();
        return Result.success(BeanUtils.copy(user, UserVo.class));
    }
    @Autowired
    private PasswordEncoder passwordEncoder;
    @PutMapping("/updateUserInfo")
    public Result updateUserInfo(@RequestBody UserInfoDto userInfoDto) {
        User user = securityUtils.getCurrentUser();
        if (userInfoDto.getOldPassword() != null) {
            if (!passwordEncoder.matches(userInfoDto.getOldPassword(), user.getPassword())) {
                return Result.error(HttpCode.OLD_PASSWORD);
            }
            user.setPassword(passwordEncoder.encode(userInfoDto.getNewPassword()));
        }
        user.setAvatar(userInfoDto.getAvatar());
        user.setNickname(userInfoDto.getNickname());
        if (userService.updateById(user)) {
            redisTemplate.opsForValue().set(AppInfo.getRedisUserKey(user.getId()), user);
            return Result.success();
        }
        return Result.error();
    }
}