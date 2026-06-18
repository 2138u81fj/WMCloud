create table t_platform
(
    id          int auto_increment
        primary key,
    username    varchar(20) not null,
    password    varchar(60) not null,
    create_time datetime    null comment '创建时间',
    update_time datetime    null comment '更新时间',
    constraint username
        unique (username)
)
    comment '平台表';

INSERT INTO b0424420wmdb.t_platform (id, username, password, create_time, update_time) VALUES (1, 'admin', '$2a$10$LYqH6p0ivNPWyyM7BX1hsu/Qedzkc875ZPVaaPrGTSZd.VfYhjt2y', '2025-07-29 16:17:08', '2025-07-29 16:17:09');
