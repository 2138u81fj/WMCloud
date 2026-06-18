package com.buka.security;

import com.buka.http.HttpCode;
import com.buka.pojo.Rider;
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
public class RiderUsernamePasswordFilter extends OncePerRequestFilter {
    @Autowired
    private JwtUtil jwtUtil;
    @Autowired
    private WriteUtils writeUtils;
    @Autowired
    private RedisTemplate<String, Object> redisTemplate;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        String token = request.getHeader("token");
        if (StringUtils.isEmpty(token)) {
            filterChain.doFilter(request, response);
            return;
        }
        if (jwtUtil.isTokenExpired(token)) {
            writeUtils.write(response, HttpCode.UN_LOGIN);
            return;
        }
        String riderId = jwtUtil.getSubjectFromToken(token);
        Rider rider = (Rider) redisTemplate.opsForValue().get(riderId);
        if (rider != null) {
            RiderUserDetails myUserDetails = new RiderUserDetails(rider);
            UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(myUserDetails, null, myUserDetails.getAuthorities());
            SecurityContextHolder.getContext().setAuthentication(authenticationToken);
            filterChain.doFilter(request, response);
        } else {
            writeUtils.write(response, HttpCode.UN_LOGIN);
        }
    }
}
