package com.buka.dto;

import lombok.Data;

@Data
public class AddShoppingCartDto {
    private Long merchantId;
    private Integer dishId;
    private Integer setmealId;
    private int num;
}
