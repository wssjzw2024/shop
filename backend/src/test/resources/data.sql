INSERT INTO category (id, name)
VALUES (1, '通勤包'), (2, '手提包'), (3, '收纳包');

INSERT INTO product (id, name, category, price, image)
VALUES (1, '轻便帆布包', '通勤包', 89.00, 'https://example.com/bag-1.jpg'),
       (2, '日常手提包', '手提包', 129.00, 'https://example.com/bag-2.jpg'),
       (3, '旅行收纳包', '收纳包', 59.00, 'https://example.com/bag-3.jpg');
