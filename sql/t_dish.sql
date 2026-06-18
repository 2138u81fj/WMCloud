create table t_dish
(
    id          int auto_increment
        primary key,
    dish_name   varchar(20)       not null comment '菜品名称',
    merchant_id int               not null comment '商家id',
    price       int               not null comment '菜品价格',
    dish_img    varchar(255)      null comment '菜品图片',
    status      tinyint default 1 null comment '状态(0:下架,1:上架)',
    create_time datetime          null comment '创建时间',
    update_time datetime          null comment '更新时间'
)
    comment '菜品表';

