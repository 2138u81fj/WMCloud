package com.buka.dto;

import lombok.Data;

@Data
public class MerchantRegisterDto {
    private String username;
    private String password;
    private String merchantName;
    private String merchantAddress;
    private String contact;
    private String province;
    private String city;
}
