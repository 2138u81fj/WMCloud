create table t_merchant_bill
(
    id          int auto_increment
        primary key,
    order_id    int      null comment '订单id',
    merchant_id int      null,
    amount      int      null comment '分账金额(订单总金额80%)',
    create_time datetime null comment '创建时间'
)
    comment '商家账单表';

