package com.buka.security;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.buka.http.HttpCode;
import com.buka.pojo.User;
import com.buka.service.UserService;
import com.buka.util.QiNiuYunUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class MyUserDetailsService implements UserDetailsService {

    @Autowired
    private UserService userService;
    @Autowired
    private QiNiuYunUtils qiNiuYunUtils;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        LambdaQueryWrapper<User> userLambdaQueryWrapper = new LambdaQueryWrapper<>();
        userLambdaQueryWrapper.eq(User::getUsername, username);
        User one = userService.getOne(userLambdaQueryWrapper);
        if (one == null) {
            throw new UsernameNotFoundException(HttpCode.USER_NOT_EXIST.getMessage());
        }
        one.setAvatar(qiNiuYunUtils.getServerUrl() + one.getAvatar());
        return new MyUserDetails(one);
    }
}
