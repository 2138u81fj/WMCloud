package com.buka.dto;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
public class AddSetmealDto {
    private String setmealName;
    private Long setmealPrice;
    private String setmealImg;
    private Long status;
    private DishDto[] dishes;
}
