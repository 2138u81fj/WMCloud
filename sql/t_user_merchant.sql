create table t_user_merchant
(
    id                   int auto_increment
        primary key,
    user_id              int      not null,
    merchant_id          int      not null,
    user_last_time       datetime null,
    merchant_last_time   datetime null,
    user_update_time     datetime null,
    merchant_update_time datetime null
)
    comment '用户商户关系表';

