INSERT INTO category (id, name)
VALUES (1, '通勤包'), (2, '手提包'), (3, '收纳包');

INSERT INTO product (id, name, category_id, price, image)
VALUES (1, '轻便帆布包', 1, 89.00, 'https://example.com/bag-1.jpg'),
       (2, '日常手提包', 2, 129.00, 'https://example.com/bag-2.jpg'),
       (3, '旅行收纳包', 3, 59.00, 'https://example.com/bag-3.jpg');
