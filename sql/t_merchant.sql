create table t_merchant
(
    id               int auto_increment
        primary key,
    username         varchar(20)          not null comment '用户名',
    avatar           varchar(255)         null comment '头像',
    password         varchar(60)          not null comment '密码',
    merchant_name    varchar(20)          not null comment '店铺名称',
    merchant_address varchar(255)         null comment '店铺地址',
    contact          varchar(20)          null comment '联系方式',
    status           tinyint(1) default 1 null comment '状态(0:封禁,1:未封禁)',
    apply_status     tinyint(1) default 0 null comment '申请状态(0:申请中,1:已通过)',
    create_time      datetime             null comment '创建时间',
    update_time      datetime             null comment '更新时间',
    province         varchar(20)          null comment '省',
    city             varchar(20)          null comment '市',
    lng              double               null comment '经度',
    lat              double               null comment '纬度',
    constraint username
        unique (username)
)
    comment '商家';

