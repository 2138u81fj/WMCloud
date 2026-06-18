package com.buka.pojo;

import com.baomidou.mybatisplus.annotation.*;

import java.io.Serializable;
import java.util.Date;
import lombok.Data;

/**
 * 
 * @TableName t_stock
 */
@TableName(value ="t_stock")
@Data
public class Stock implements Serializable {
    /**
     * 
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private Long id;

    /**
     * 菜品id
     */
    @TableField(value = "dish_id")
    private Long dishId;

    /**
     * 库存数量
     */
    @TableField(value = "total_stock")
    private Integer totalStock;

    /**
     * 锁定库存数量
     */
    @TableField(value = "lock_stock")
    private Integer lockStock;

    /**
     * 当前库存数量
     */
    @TableField(value = "now_stock")
    private Integer nowStock;

    /**
     * 创建时间
     */
    @TableField(value = "create_time",fill= FieldFill.INSERT)
    private Date createTime;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}