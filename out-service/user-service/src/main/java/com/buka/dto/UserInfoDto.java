package com.buka.dto;

import lombok.Data;

@Data
public class UserInfoDto {
    private String avatar;
    private String nickname;
    private String newPassword;
    private String oldPassword;
}
