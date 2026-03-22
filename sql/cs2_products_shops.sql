-- ----------------------------
-- CS2 店铺表
-- ----------------------------
drop table if exists shops;
create table shops (
  id          bigint(20)      not null auto_increment comment '店铺ID',
  name        varchar(100)    not null                comment '店铺名称',
  logo        varchar(255)    default null            comment '店铺logo',
  created_at  datetime                                comment '创建时间',
  primary key (id)
) engine=innodb comment = 'CS2店铺表';

-- ----------------------------
-- CS2 商品表
-- ----------------------------
drop table if exists products;
create table products (
  id          bigint(20)      not null auto_increment comment '商品ID',
  name        varchar(200)    not null                comment '商品名称',
  price       decimal(18,2)   not null default 0      comment '商品价格',
  stock       bigint(20)      not null default 0      comment '库存',
  type        varchar(50)     default null            comment '商品类型',
  rarity      varchar(50)     default null            comment '稀有度',
  description varchar(1000)   default null            comment '描述',
  status      varchar(20)     not null default 'on_sale' comment '上架状态',
  shop_id     bigint(20)      default null            comment '所属店铺ID',
  created_at  datetime                                comment '创建时间',
  updated_at  datetime                                comment '更新时间',
  primary key (id),
  key idx_products_shop_id (shop_id)
) engine=innodb comment = 'CS2商品表';
