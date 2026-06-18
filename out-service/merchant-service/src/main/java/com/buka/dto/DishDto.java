package com.buka.dto;


import lombok.Data;

@Data
public class DishDto {
    private Long id;
    private String dishName;
    private Long merchantId;
    private Long price;
    private String dishImg;

    private Long setmealNum; // 套餐添加：单品数量
}
