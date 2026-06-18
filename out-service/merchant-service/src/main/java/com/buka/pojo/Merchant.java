package com.buka.pojo;

import com.baomidou.mybatisplus.annotation.*;

import java.io.Serializable;
import java.util.Date;
import lombok.Data;

/**
 * 商家
 * @TableName t_merchant
 */
@TableName(value ="t_merchant")
@Data
public class Merchant implements Serializable {
    /**
     * 
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private Long id;

    /**
     * 用户名
     */
    @TableField(value = "username")
    private String username;

    /**
     * 头像
     */
    @TableField(value = "avatar")
    private String avatar;

    /**
     * 密码
     */
    @TableField(value = "password")
    private String password;

    /**
     * 店铺名称
     */
    @TableField(value = "merchant_name")
    private String merchantName;

    /**
     * 店铺地址
     */
    @TableField(value = "merchant_address")
    private String merchantAddress;

    /**
     * 联系方式
     */
    @TableField(value = "contact")
    private String contact;

    /**
     * 状态(0:封禁,1:未封禁)
     */
    @TableField(value = "status")
    private Integer status;

    /**
     * 申请状态(0:申请中,1:已通过)
     */
    @TableField(value = "apply_status")
    private Integer applyStatus;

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
     * 省
     */
    @TableField(value = "province")
    private String province;

    /**
     * 市
     */
    @TableField(value = "city")
    private String city;

    /**
     * 经度
     */
    @TableField(value = "lng")
    private Double lng;

    /**
     * 纬度
     */
    @TableField(value = "lat")
    private Double lat;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}