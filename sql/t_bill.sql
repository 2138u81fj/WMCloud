create table t_bill
(
    id          int auto_increment
        primary key,
    order_id    int      null comment '订单id',
    amount      int      null comment '分账金额(订单总金额20%)',
    create_time datetime null comment '创建时间'
)
    comment '平台账单表';

