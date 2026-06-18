package com.buka.security;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.buka.http.HttpCode;
import com.buka.pojo.Rider;
import com.buka.service.RiderService;
import com.buka.util.QiNiuYunUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class RiderUserDetailsService implements UserDetailsService {

    @Autowired
    private RiderService riderService;
    @Autowired
    private QiNiuYunUtils qiNiuYunUtils;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        LambdaQueryWrapper<Rider> userLambdaQueryWrapper = new LambdaQueryWrapper<>();
        userLambdaQueryWrapper.eq(Rider::getUsername, username);
        Rider one = riderService.getOne(userLambdaQueryWrapper);
        if (one == null) {
            throw new UsernameNotFoundException(HttpCode.USER_NOT_EXIST.getMessage());
        }
        one.setAvatar(qiNiuYunUtils.getServerUrl() + one.getAvatar());
        return new RiderUserDetails(one);
    }
}
