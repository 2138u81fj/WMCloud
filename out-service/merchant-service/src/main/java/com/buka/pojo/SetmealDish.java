package com.buka.pojo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import lombok.Data;

/**
 * 套餐菜品关系表
 * @TableName t_setmeal_dish
 */
@TableName(value ="t_setmeal_dish")
@Data
public class SetmealDish implements Serializable {
    /**
     * 
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 套餐id
     */
    @TableField(value = "setmeal_id")
    private Long setmealId;

    /**
     * 菜品id
     */
    @TableField(value = "dish_id")
    private Long dishId;

    /**
     * 菜品名称(冗余字段)
     */
    @TableField(value = "name")
    private String name;

    /**
     * 单品数量
     */
    @TableField(value = "num")
    private Long num;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}