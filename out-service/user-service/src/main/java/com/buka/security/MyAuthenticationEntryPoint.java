package com.buka.security;

import com.buka.http.HttpCode;
import com.buka.util.WriteUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@Component
public class MyAuthenticationEntryPoint implements AuthenticationEntryPoint {
    @Autowired
    private WriteUtils writeUtils;

    @Override
    public void commence(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse, AuthenticationException e) throws IOException, ServletException {
        e.printStackTrace();
//        if (e instanceof BadCredentialsException){
//            writeUtils.write(httpServletResponse, HttpCode.USER_OR_PASS);
//            return;
//        }
        writeUtils.write(httpServletResponse, HttpCode.UN_LOGIN);
    }
}
