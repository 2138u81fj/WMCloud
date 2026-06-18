package com.buka.pojo;

import com.baomidou.mybatisplus.annotation.*;

import java.io.Serializable;
import java.util.Date;
import lombok.Data;

/**
 * 菜品表
 * @TableName t_dish
 */
@TableName(value ="t_dish")
@Data
public class Dish implements Serializable {
    /**
     * 
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 菜品名称
     */
    @TableField(value = "dish_name")
    private String dishName;

    /**
     * 商家id
     */
    @TableField(value = "merchant_id")
    private Long merchantId;

    /**
     * 菜品价格
     */
    @TableField(value = "price")
    private Long price;

    /**
     * 菜品图片
     */
    @TableField(value = "dish_img")
    private String dishImg;

    /**
     * 状态(0:下架,1:上架)
     */
    @TableField(value = "status")
    private Integer status;

    /**
     * 创建时间
     */
    @TableField(value = "create_time",fill = FieldFill.INSERT)
    private Date createTime;

    /**
     * 更新时间
     */
    @TableField(value = "update_time",fill = FieldFill.INSERT_UPDATE)
    private Date updateTime;

    /**
     * 是否限购（1:是,0:否)
     */
    @TableField(value = "is_limit")
    private Integer isLimit;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}