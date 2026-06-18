create table t_user
(
    id          int auto_increment
        primary key,
    username    varchar(20)       not null,
    avatar      varchar(255)      null comment '头像',
    password    varchar(60)       not null,
    nickname    varchar(20)       null comment '昵称',
    status      tinyint default 1 null comment '状态(1:未封禁，2:封禁)',
    create_time datetime          not null,
    update_time datetime          null,
    address_id  int               null comment '默认地址id',
    constraint username
        unique (username)
)
    comment '用户';

