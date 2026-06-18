package com.buka.security;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.buka.http.HttpCode;
import com.buka.pojo.Platform;
import com.buka.service.PlatformService;
import com.buka.util.QiNiuYunUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class AdminUserDetailsService implements UserDetailsService {

    @Autowired
    private PlatformService platformService;
    @Autowired
    private QiNiuYunUtils qiNiuYunUtils;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        LambdaQueryWrapper<Platform> userLambdaQueryWrapper = new LambdaQueryWrapper<>();
        userLambdaQueryWrapper.eq(Platform::getUsername, username);
        Platform one = platformService.getOne(userLambdaQueryWrapper);
        if (one == null) {
            throw new UsernameNotFoundException(HttpCode.USER_NOT_EXIST.getMessage());
        }
        return new AdminUserDetails(one);
    }
}
