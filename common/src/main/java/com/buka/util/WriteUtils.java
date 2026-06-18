package com.buka.util;

import com.alibaba.fastjson.JSON;
import com.buka.http.HttpCode;
import com.buka.result.Result;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@Component
public class WriteUtils {

//    @Autowired
//    private CorsInfo corsInfo;

    public void write(HttpServletResponse response, HttpCode httpCode) throws IOException {
        response.setContentType("text/html");
        response.setCharacterEncoding("UTF-8");
//        settingCors(response);
        response.getWriter().write(JSON.toJSONString(Result.error(httpCode)));
    }
//
//    public void settingCors(HttpServletResponse response) {
//        response.setHeader("Access-Control-Allow-Origin", corsInfo.getAllowedOrigins());
//        response.setHeader("Access-Control-Allow-Credentials", "true");
//        response.setHeader("Access-Control-Allow-Methods", "*");
//        response.setHeader("Access-Control-Allow-Headers", "*");
//    }
}
