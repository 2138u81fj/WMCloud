package com.buka.pojo;

import com.baomidou.mybatisplus.annotation.*;

import java.io.Serializable;
import java.util.Date;
import lombok.Data;

/**
 * 套餐表
 * @TableName t_setmeal
 */
@TableName(value ="t_setmeal")
@Data
public class Setmeal implements Serializable {
    /**
     * 
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 套餐名称
     */
    @TableField(value = "setmeal_name")
    private String setmealName;

    /**
     * 商家id
     */
    @TableField(value = "merchant_id")
    private Long merchantId;

    /**
     * 套餐价格(分)
     */
    @TableField(value = "setmeal_price")
    private Long setmealPrice;

    /**
     * 套餐图片
     */
    @TableField(value = "setmeal_img")
    private String setmealImg;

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

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}