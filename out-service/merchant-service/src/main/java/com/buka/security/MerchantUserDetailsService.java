package com.buka.security;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.buka.http.HttpCode;
import com.buka.pojo.Merchant;
import com.buka.service.MerchantService;
import com.buka.util.QiNiuYunUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class MerchantUserDetailsService implements UserDetailsService {

    @Autowired
    private MerchantService merchantService;
    @Autowired
    private QiNiuYunUtils qiNiuYunUtils;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        LambdaQueryWrapper<Merchant> userLambdaQueryWrapper = new LambdaQueryWrapper<>();
        userLambdaQueryWrapper.eq(Merchant::getUsername, username);
        Merchant one = merchantService.getOne(userLambdaQueryWrapper);
        if (one == null) {
            throw new UsernameNotFoundException(HttpCode.USER_NOT_EXIST.getMessage());
        }
        one.setAvatar(qiNiuYunUtils.getServerUrl() + one.getAvatar());
        return new MerchantUserDetails(one);
    }
}
