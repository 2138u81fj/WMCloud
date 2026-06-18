package com.buka.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.buka.dto.RiderLoginDto;
import com.buka.dto.RiderRegisterDto;
import com.buka.http.HttpCode;
import com.buka.info.AppInfo;
import com.buka.pojo.Rider;
import com.buka.result.Result;
import com.buka.security.MyUserDetailsInterface;
import com.buka.service.RiderService;
import com.buka.mapper.RiderMapper;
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
* @description 针对表【t_rider(骑手表)】的数据库操作Service实现
* @createDate 2025-10-22 18:08:48
*/
@Service
public class RiderServiceImpl extends ServiceImpl<RiderMapper, Rider>
    implements RiderService{
    @Autowired
    private AuthenticationManager authenticationManager;
    @Autowired
    private RedisTemplate<String, Object> redisTemplate;
    @Autowired
    private JwtUtil jwtUtil;
    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public Result login(RiderLoginDto riderLoginDto) {
        UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(riderLoginDto.getUsername(), riderLoginDto.getPassword());
        Authentication authenticate = authenticationManager.authenticate(authenticationToken);
        System.out.println(authenticate);
        if (authenticate != null) {
            MyUserDetailsInterface<Rider> userDetails = (MyUserDetailsInterface<Rider>) authenticate.getPrincipal();
            String redisKey = AppInfo.getRedisRiderKey(userDetails.getUser().getId());
            String token = jwtUtil.getToken(redisKey);
            redisTemplate.opsForValue().set(redisKey, userDetails.getUser(), 30, TimeUnit.MINUTES);
            return Result.success(token);
        }
        return Result.error(HttpCode.USER_OR_PASS);
    }

    @Override
    public Result register(RiderRegisterDto riderRegisterDto) {
        Rider rider = getOne(new QueryWrapper<Rider>().eq("username", riderRegisterDto.getUsername()));
        if (rider != null) {
            return Result.error(HttpCode.USER_EXIST);
        }
        rider = new Rider();
        rider.setUsername(riderRegisterDto.getUsername());
        rider.setPassword(passwordEncoder.encode(riderRegisterDto.getPassword()));
        rider.setTrueName(riderRegisterDto.getTrueName());
        rider.setPhone(riderRegisterDto.getPhone());
        rider.setStatus(1);
        rider.setApplyStatus(0);
        return save(rider) ? Result.success() : Result.error();
    }

}




