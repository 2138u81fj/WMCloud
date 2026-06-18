package com.buka.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.buka.dto.UserLoginDto;
import com.buka.dto.UserRegisterDto;
import com.buka.http.HttpCode;
import com.buka.info.AppInfo;
import com.buka.pojo.User;
import com.buka.result.Result;
import com.buka.security.MyUserDetailsInterface;
import com.buka.service.UserService;
import com.buka.mapper.UserMapper;
import com.buka.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

/**
* @author Lenovo
* @description 针对表【t_user(用户)】的数据库操作Service实现
* @createDate 2025-10-20 21:14:09
*/
@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User>
    implements UserService{


    @Autowired
    private AuthenticationManager authenticationManager;
    @Autowired
    private RedisTemplate<String, Object> redisTemplate;
    @Autowired
    private JwtUtil jwtUtil;
    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public Result login(UserLoginDto userLoginDto) {
        UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(userLoginDto.getUsername(), userLoginDto.getPassword());
        Authentication authenticate = authenticationManager.authenticate(authenticationToken);
        if (authenticate != null) {
            MyUserDetailsInterface<User> userDetails = (MyUserDetailsInterface<User>) authenticate.getPrincipal();
            String redisKey = AppInfo.getRedisUserKey(userDetails.getUser().getId());
            String token = jwtUtil.getToken(redisKey);
            redisTemplate.opsForValue().set(redisKey, userDetails.getUser(), 30, TimeUnit.MINUTES);
            return Result.success(token);
        }
        return Result.error(HttpCode.USER_OR_PASS);
    }

    @Override
    public Result register(UserRegisterDto userRegisterDto) {
        User one = getOne(new LambdaQueryWrapper<User>().eq(User::getUsername, userRegisterDto.getUsername()));
        if (one != null) {
            return Result.error(HttpCode.USER_EXIST);
        }
        one = new User();
        one.setUsername(userRegisterDto.getUsername());
        one.setAvatar(userRegisterDto.getAvatar());
        one.setPassword(passwordEncoder.encode(userRegisterDto.getPassword()));
        one.setNickname(userRegisterDto.getNickname());
        return save(one) ? Result.success() : Result.error();
    }

}




