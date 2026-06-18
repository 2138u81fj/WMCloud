create table t_setmeal_dish
(
    id         int auto_increment
        primary key,
    setmeal_id int         null comment '套餐id',
    dish_id    int         null comment '菜品id',
    name       varchar(20) null comment '菜品名称(冗余字段)',
    num        int         null comment '单品数量'
)
    comment '套餐菜品关系表';

