package com.buka.result;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.Date;

@Data
@AllArgsConstructor
public class NormalMessageResult {
    private Integer senderId;
    private Object sender;
    private String message;
    private Date time;

    public NormalMessageResult(Integer senderId, String message, Date time) {
        this.senderId = senderId;
        this.message = message;
        this.time = time;
    }
}
