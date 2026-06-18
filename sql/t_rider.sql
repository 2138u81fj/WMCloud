create table t_rider
(
    id           int auto_increment comment 'id'
        primary key,
    username     varchar(20)       not null comment '用户名',
    avatar       varchar(255)      null comment '头像',
    password     varchar(60)       not null comment '密码',
    true_name    varchar(20)       null comment '真实姓名',
    phone        varchar(11)       null comment '手机号',
    status       tinyint default 1 null comment '状态(0封禁、1未封禁)',
    apply_status tinyint default 0 null comment '0:申请中，1：已通过',
    create_time  datetime          null comment '创建时间',
    update_time  datetime          null comment '更新时间'
)
    comment '骑手表';

