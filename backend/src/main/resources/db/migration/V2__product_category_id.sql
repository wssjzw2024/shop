USE shop;

INSERT INTO category (name)
SELECT DISTINCT p.category
FROM product p
LEFT JOIN category c ON c.name = p.category
WHERE c.id IS NULL;

ALTER TABLE product
    ADD COLUMN category_id BIGINT NULL;

UPDATE product p
JOIN category c ON c.name = p.category
SET p.category_id = c.id;

ALTER TABLE product
    MODIFY COLUMN category_id BIGINT NOT NULL,
    ADD INDEX idx_product_category_id (category_id),
    ADD CONSTRAINT fk_product_category
        FOREIGN KEY (category_id) REFERENCES category (id),
    DROP COLUMN category;
