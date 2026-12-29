CREATE DATABASE IF NOT EXISTS shop
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE shop;

CREATE TABLE IF NOT EXISTS category (
    id BIGINT NOT NULL AUTO_INCREMENT,
    name VARCHAR(50) NOT NULL,
    PRIMARY KEY (id),
    UNIQUE KEY uk_category_name (name)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4
  COLLATE = utf8mb4_unicode_ci;

INSERT INTO category (id, name)
VALUES (1, '通勤包'),
       (2, '手提包'),
       (3, '收纳包')
ON DUPLICATE KEY UPDATE name = VALUES(name);

CREATE TABLE IF NOT EXISTS product (
    id BIGINT NOT NULL AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    category VARCHAR(50) NOT NULL,
    price DECIMAL(10, 2) NOT NULL,
    image VARCHAR(500) NOT NULL,
    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    PRIMARY KEY (id)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4
  COLLATE = utf8mb4_unicode_ci;

INSERT INTO product (id, name, category, price, image)
VALUES (1, '轻便帆布包', '通勤包', 89.00,
        'https://images.unsplash.com/photo-1590874103328-eac38a683ce7?w=640'),
       (2, '日常手提包', '手提包', 129.00,
        'https://images.unsplash.com/photo-1590874103328-eac38a683ce7?w=640'),
       (3, '旅行收纳包', '收纳包', 59.00,
        'https://images.unsplash.com/photo-1590874103328-eac38a683ce7?w=640')
ON DUPLICATE KEY UPDATE name     = VALUES(name),
                        category = VALUES(category),
                        price    = VALUES(price),
                        image    = VALUES(image);
