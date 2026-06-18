package com.buka.security;

import com.buka.http.HttpCode;
import com.buka.util.WriteUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.web.access.AccessDeniedHandler;
import org.springframework.stereotype.Component;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@Component
public class MerchantAccessDeniedHandler implements AccessDeniedHandler {
    @Autowired
    private WriteUtils writeUtils;

    @Override
    public void handle(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse, AccessDeniedException e) throws IOException, ServletException {
        e.printStackTrace();
        writeUtils.write(httpServletResponse, HttpCode.ACCESS_DENIED);
    }
}
