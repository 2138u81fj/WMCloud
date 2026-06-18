create table t_address
(
    id      int auto_increment
        primary key,
    user_id int               null comment '用户id',
    name    varchar(20)       null comment '姓名',
    gender  tinyint default 1 null comment '性别,1:男，2：女',
    phone   varchar(11)       null comment '手机号',
    address varchar(255)      null comment '详细地址',
    lng     double            null comment '经度',
    lat     double            null comment '纬度'
)
    comment '地址表';

