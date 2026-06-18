package com.buka.dto;

import lombok.Data;

@Data
public class UserRegisterDto {
    private String username;
    /**
     * 头像
     */
    private String avatar;
    private String password;
    /**
     * 昵称
     */
    private String nickname;
}
