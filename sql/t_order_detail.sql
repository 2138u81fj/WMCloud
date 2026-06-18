create table t_order_detail
(
    id           int auto_increment
        primary key,
    order_id     int         null comment '订单id',
    dish_id      int         null comment '菜品id',
    setmeal_id   int         null comment '套餐id',
    num          int         null comment '数量',
    name         varchar(20) not null comment '菜品名/套餐名',
    setmeal_body text        null comment '套餐中菜品数据 json格式',
    price        int         not null comment '总金额'
)
    comment '订单详情表';

