package com.buka.dto;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
public class AddressDto {
    private String name;
    private int gender;
    private String phone;
    private String address;
    private int isDefault;
}
