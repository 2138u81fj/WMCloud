package com.buka.result;

import com.alibaba.fastjson.JSON;
import lombok.Data;

@Data
public class MessageResult {
    // 普通消息
    public static final int NORMAL_MESSAGE = 1;
    // 订单监听
    public static final int ORDER_LISTENER_MESSAGE = 2;
    /**
     * 普通消息：1
     */
    private int code;// 消息类型
    private Object data;

    public MessageResult(int code, Object data) {
        this.code = code;
        this.data = data;
    }

    public static String getJsonString(int code, Object data) {
        return JSON.toJSONString(new MessageResult(code, data));
    }


}
