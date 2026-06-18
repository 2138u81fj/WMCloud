create table t_setmeal
(
    id            int auto_increment
        primary key,
    setmeal_name  varchar(20)          not null comment '套餐名称',
    merchant_id   int                  not null comment '商家id',
    setmeal_price int                  not null comment '套餐价格(分)',
    setmeal_img   varchar(255)         null comment '套餐图片',
    status        tinyint(1) default 1 null comment '状态(0:下架,1:上架)',
    create_time   datetime             null comment '创建时间',
    update_time   datetime             null comment '更新时间'
)
    comment '套餐表';

