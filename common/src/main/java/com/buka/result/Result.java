package com.buka.result;

import com.buka.http.HttpCode;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class Result {
    private int code;
    private String msg;
    private Object data;

    public static Result success(Object data) {
        return new Result(HttpCode.SUCCESS.getCode(), HttpCode.SUCCESS.getMessage(), data);
    }

    public static Result success() {
        return success(null);
    }

    public static Result error(HttpCode code) {
        return new Result(code.getCode(), code.getMessage(), null);
    }

    public static Result error() {
        return error(HttpCode.ERROR);
    }

    public static Result error(String message) {
        return new Result(HttpCode.ERROR.getCode(), message, null);
    }

    public static Result error(HttpCode httpCode, String message) {
        return new Result(httpCode.getCode(), message, null);
    }
}
