package com.buka.security;

import com.buka.info.AppInfo;
import com.buka.http.HttpCode;
import com.buka.pojo.Merchant;
import com.buka.util.JwtUtil;
import com.buka.util.WriteUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@Component
public class MerchantUsernamePasswordFilter extends OncePerRequestFilter {
    @Autowired
    private JwtUtil jwtUtil;
    @Autowired
    private WriteUtils writeUtils;
    @Autowired
    private RedisTemplate<String, Object> redisTemplate;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        if ("true".equals(request.getHeader("inner-server"))) {
            Merchant merchant = new Merchant();
            merchant.setUsername("innerServer");
            MerchantUserDetails myUserDetails = new MerchantUserDetails(merchant);
            UsernamePasswordAuthenticationToken authenticationToken=new UsernamePasswordAuthenticationToken(myUserDetails, null, myUserDetails.getAuthorities());
            SecurityContextHolder.getContext().setAuthentication(authenticationToken);
            filterChain.doFilter(request, response);
        }
        else{
            String token = request.getHeader("token");
            if (StringUtils.isEmpty(token)) {
                filterChain.doFilter(request, response);
                return;
            }
            if (jwtUtil.isTokenExpired(token)) {
                writeUtils.write(response, HttpCode.UN_LOGIN);
                return;
            }
            String userId = jwtUtil.getSubjectFromToken(token);
            Merchant merchant = (Merchant) redisTemplate.opsForValue().get(userId);
            if (merchant != null) {
                MerchantUserDetails myUserDetails = new MerchantUserDetails(merchant);
                UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(myUserDetails, null, myUserDetails.getAuthorities());
                SecurityContextHolder.getContext().setAuthentication(authenticationToken);
                filterChain.doFilter(request, response);
            } else {
                writeUtils.write(response, HttpCode.UN_LOGIN);
            }
        }
    }
}
