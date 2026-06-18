package com.buka.dto;

import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Objects;

@Data
public class AddDishDto {
    private String dishName;
    private Long price;
    private String dishImg;
    private Integer status;
    private Integer isLimit;
    private Integer stock;//库存//应该是totalStock 但是前端写的stock 不改变了
}
