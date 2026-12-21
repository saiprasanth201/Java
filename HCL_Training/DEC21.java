// 21 Dec 
// TOPIC : BACKEND-SQL.

/* 
USE food_del_db;

SHOW TABLES;

SELECT * FROM customers;
SELECT * FROM restaurants;
SELECT * FROM menu_items;
SELECT * FROM orders;
SELECT * FROM order_items;
SELECT * FROM payments;
*/

/* 
order vs order_items difference - 

SELECT
o.order_id,
o.order_date,
oi.item_id,
oi.quantity,
oi.unit_price,
(oi.quantity * oi.unit_price) AS line_total
FROM orders o
JOIN order_items oi ON oi.order_id = o.order_id
WHERE o.order_id = 101;
*/

/*
-- CREATE TABLE payments(

-- payement_id INT AUTO_INCREMENT PRIMARY KEY,
-- order_id INT NOT NULL UNIQUE,
-- payment_method VARCHAR(40) NOT NULL,
-- payment_status VARCHAR(40) NOT NULL,
-- amount DECIMAL(10,2) NOT NULL,

-- CONSTRAINT fk_payments_order
-- FOREIGN KEY (order_id)
-- REFERENCES orders (order_id)

-- );

USE food_del_db;

-- INSERT INTO customers(cusotmer_name, phone, city)
-- VALUES ('prudhvi', '9182063355', 'patai'),
-- ('raghu', '9182063355', 'patai');

// or & and operators:
SELECT *
FROM customers
WHERE city = 'patai'
AND/OR customer_name = 'raghu'

// in & not in & BETWEEN operator:
SELECT *
FROM customers
WHERE city IN('patai','pune','earth515')

SELECT *
FROM customers
WHERE city NOT IN('patai','pune','earth515')

select * 
from menu_items
where price BETWEEN 1000 AND 500;

// Like operator:
-- Starts with "Burger"
SELECT * FROM menu_items WHERE item_name LIKE 'Burger%';
-- Ends with "Bowl"
SELECT * FROM menu_items WHERE item_name LIKE '%Bowl';
-- Contains "chicken" anywhere
SELECT * FROM menu_items WHERE item_name LIKE '%chicken%';
-- second character
SELECT * FROM menu_items WHERE item_name LIKE '_e%';

// update & delete operators:

UPDATE customers
SET phone = '100'
WHERE customer_id = 20
DELETE FROM menu_items
--WHERE item id = 1
SELECT * FROM menu_items
TRUNCATE TABLE customers;
DROP TABLE customers;

SELECT
    c.customer_name,
    o.order_id,
    o.order_date,
    o.total_amount
FROM customers c
INNER JOIN orders o
    ON c.customer_id = o.customer_id;


    SELECT
    c.customer_name,
    o.order_id,
    o.order_date,
    r.restaurant_name,
    o.total_amount
    FROM cutomers c
    INNER JOIN orders o
    ON c.customer_ido.customer_id
    INNER JOIN restaurant r
    ON o.restaurant_id = r.restaurant_id
*/