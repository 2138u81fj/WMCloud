package com.buka.system;

import com.buka.http.HttpCode;
import lombok.Getter;

@Getter
public class SystemException extends RuntimeException {
    private final HttpCode httpCode;

    public SystemException(HttpCode httpCode) {
        super(httpCode.getMessage());
        this.httpCode = httpCode;
    }

    public SystemException(HttpCode httpCode, String message) {
        super(message);
        this.httpCode = httpCode;
    }
}
