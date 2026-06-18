package com.buka.vo;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class AddressVo {

    /**
     *
     */
    private Long id;

    /**
     * 姓名
     */
    private String name;

    /**
     * 性别,1:男，2：女
     */
    private Integer gender;

    /**
     * 手机号
     */
    private String phone;

    /**
     * 详细地址
     */
    private String address;

    @JsonProperty("isDefault")
    private boolean isDefault;
}
