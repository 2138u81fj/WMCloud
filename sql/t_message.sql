create table t_message
(
    id          int auto_increment
        primary key,
    user_id     int          null comment '用户id',
    merchant_id int          null comment '商家id',
    status      tinyint      null comment '状态(1：发送者是用户，2：发送者是商家)',
    message     varchar(255) null comment '消息',
    create_time datetime     null comment '创建时间'
)
    comment '用户商家消息表';

