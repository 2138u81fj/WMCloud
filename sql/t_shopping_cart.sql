create table t_shopping_cart
(
    id          int auto_increment
        primary key,
    user_id     int         null comment '用户id',
    dish_id     int         null comment '菜品id',
    setmeal_id  int         null comment '套餐id',
    merchant_id int         null comment '商家id',
    num         int         not null comment '数量',
    name        varchar(20) not null comment '菜品/套餐名(冗余字段)',
    price       int         not null comment '总金额'
)
    comment '购物车表';

