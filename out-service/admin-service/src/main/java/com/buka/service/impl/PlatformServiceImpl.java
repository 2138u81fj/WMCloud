package com.buka.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.buka.dto.PlatformLoginDto;
import com.buka.http.HttpCode;
import com.buka.info.AppInfo;
import com.buka.pojo.Platform;
import com.buka.result.Result;
import com.buka.security.MyUserDetailsInterface;
import com.buka.service.PlatformService;
import com.buka.mapper.PlatformMapper;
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
* @description 针对表【t_platform(平台表)】的数据库操作Service实现
* @createDate 2025-10-22 18:06:19
*/
@Service
public class PlatformServiceImpl extends ServiceImpl<PlatformMapper, Platform>
    implements PlatformService{

    @Autowired
    private AuthenticationManager authenticationManager;
    @Autowired
    private RedisTemplate<String, Object> redisTemplate;
    @Autowired
    private JwtUtil jwtUtil;
    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public Result login(PlatformLoginDto platformLoginDto) {
        UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(platformLoginDto.getUsername(), platformLoginDto.getPassword());
        Authentication authenticate = authenticationManager.authenticate(authenticationToken);
        if (authenticate != null) {
            MyUserDetailsInterface<Platform> userDetails = (MyUserDetailsInterface<Platform>) authenticate.getPrincipal();
            String redisKey = AppInfo.getRedisPlatformKey(userDetails.getUser().getId());
            String token = jwtUtil.getToken(redisKey);
            redisTemplate.opsForValue().set(redisKey, userDetails.getUser(), 30, TimeUnit.MINUTES);
            return Result.success(token);
        }
        return Result.error(HttpCode.USER_OR_PASS);
    }
}




