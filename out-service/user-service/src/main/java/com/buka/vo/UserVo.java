package com.buka.vo;

import lombok.Data;

@Data
public class UserVo {

    private String username;
    /**
     * 头像
     */
    private String avatar;

    /**
     * 昵称
     */
    private String nickname;
}
