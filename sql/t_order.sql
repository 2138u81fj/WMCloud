create table t_order
(
    id           int auto_increment
        primary key,
    order_num    varchar(20)   null comment '订单号',
    user_id      int           null comment '用户id',
    order_status tinyint       null comment '订单状态(0:待支付，1:已支付(待派送)，2:派送中，3:已送达，4:待退款，5:已退款，6:已完成(最终)，7:已超时(最终))',
    merchant_id  int           null comment '商家id',
    rider_id     int           null comment '骑手id',
    total_price  int           null comment '订单价格(分)',
    create_time  datetime      not null comment '创建时间',
    update_time  datetime      not null comment '更新时间',
    true_name    varchar(20)   not null comment '配送地址姓名',
    gender       int           not null comment '配送地址性别',
    phone        varchar(11)   not null comment '配送地址联系方式',
    address      varchar(255)  not null comment '配送详细地址',
    timeout      datetime      not null,
    version      int default 0 not null comment '版本',
    distance     int           null comment '订单距离',
    address_lng  double        null comment '配送地址经度',
    address_lat  double        null comment '配送地址纬度'
)
    comment '订单表';

