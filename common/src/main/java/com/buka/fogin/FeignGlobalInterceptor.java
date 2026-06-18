package com.buka.fogin;

import feign.RequestInterceptor;
import feign.RequestTemplate;

public class FeignGlobalInterceptor implements RequestInterceptor {
    @Override
    public void apply(RequestTemplate requestTemplate) {
        requestTemplate.header("inner-server", "true" );
    }
}
