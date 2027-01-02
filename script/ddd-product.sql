-- MySQL 商品模块。请先选择目标数据库，已有同名表将跳过。
SET NAMES utf8mb4;

CREATE TABLE IF NOT EXISTS `product_brand` (
    `id`            BIGINT NOT NULL AUTO_INCREMENT COMMENT '品牌 ID',
    `brand_cn_name` VARCHAR(100) NOT NULL COMMENT '品牌中文名称',
    `brand_en_name` VARCHAR(100) COMMENT '品牌英文名称',
    `brand_story`   TEXT COMMENT '品牌故事',
    `logo_url`      VARCHAR(1024) COMMENT '品牌 Logo 地址',
    `display_order` INT NOT NULL DEFAULT 0 COMMENT '显示顺序',
    `create_time`   DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time`   DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '修改时间',
    `del_flag`      TINYINT NOT NULL DEFAULT 0 COMMENT '删除标志，0 正常，1 已删除',
    PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='商品品牌';

CREATE TABLE IF NOT EXISTS `product_category` (
    `id`            BIGINT NOT NULL AUTO_INCREMENT COMMENT '分类 ID',
    `category_name` VARCHAR(100) NOT NULL COMMENT '分类名称',
    `parent_id`     BIGINT NOT NULL DEFAULT 0 COMMENT '父分类 ID，0 表示顶级分类',
    `level`         INT NOT NULL DEFAULT 1 COMMENT '分类层级',
    `icon_url`      VARCHAR(1024) COMMENT '分类图标地址',
    `display_order` INT NOT NULL DEFAULT 0 COMMENT '显示顺序',
    `status`        TINYINT NOT NULL DEFAULT 0 COMMENT '展示状态，0 展示，1 隐藏',
    `create_time`   DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time`   DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '修改时间',
    `del_flag`      TINYINT NOT NULL DEFAULT 0 COMMENT '删除标志，0 正常，1 已删除',
    PRIMARY KEY (`id`),
    KEY `idx_parent_order` (`parent_id`, `display_order`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='商品分类';

CREATE TABLE IF NOT EXISTS `product_spu` (
    `id`               BIGINT NOT NULL AUTO_INCREMENT COMMENT '商品 SPU ID',
    `category_id`      BIGINT NOT NULL COMMENT '分类 ID，关联 product_category.id',
    `brand_id`         BIGINT NOT NULL COMMENT '品牌 ID，关联 product_brand.id',
    `product_name`     VARCHAR(255) NOT NULL COMMENT '商品名称',
    `product_model`    VARCHAR(100) COMMENT '商品型号',
    `product_detail`   MEDIUMTEXT COMMENT '商品详情',
    `pic_url`          VARCHAR(1024) COMMENT '商品主图地址',
    `unit`             VARCHAR(32) COMMENT '计量单位',
    `sale_status`      TINYINT NOT NULL DEFAULT 1 COMMENT '发布状态，0 发布，1 未发布',
    `recommend_status` TINYINT NOT NULL DEFAULT 1 COMMENT '推荐状态，0 推荐，1 非推荐',
    `create_time`      DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time`      DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '修改时间',
    `del_flag`         TINYINT NOT NULL DEFAULT 0 COMMENT '删除标志，0 正常，1 已删除',
    PRIMARY KEY (`id`),
    KEY `idx_category_id` (`category_id`),
    KEY `idx_brand_id` (`brand_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='商品 SPU';

CREATE TABLE IF NOT EXISTS `product_sku` (
    `id`               BIGINT NOT NULL COMMENT '商品 SKU ID，由应用生成',
    `product_id`       BIGINT NOT NULL COMMENT '商品 SPU ID，关联 product_spu.id',
    `origin_price`     DECIMAL(10, 2) NOT NULL COMMENT '原价',
    `discount_price`   DECIMAL(10, 2) COMMENT '折扣价',
    `stock_count`      INT NOT NULL DEFAULT 0 COMMENT '剩余库存',
    `lock_stock_count` INT NOT NULL DEFAULT 0 COMMENT '锁定库存',
    `sale_stock_count` INT NOT NULL DEFAULT 0 COMMENT '销售数量',
    `pic_url`          VARCHAR(1024) COMMENT 'SKU 图片地址',
    `sku_detail`       TEXT COMMENT 'SKU 详情',
    `create_time`      DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time`      DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '修改时间',
    `del_flag`         TINYINT NOT NULL DEFAULT 0 COMMENT '删除标志，0 正常，1 已删除',
    PRIMARY KEY (`id`),
    KEY `idx_product_id` (`product_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='商品 SKU';
