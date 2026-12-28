-- Practice Exercise: Food Delivery App Schema and Queries (MySQL)

CREATE DATABASE IF NOT EXISTS food_del_db;
USE food_del_db;

-- Customer details
CREATE TABLE customers (
    customer_id   INT AUTO_INCREMENT PRIMARY KEY,
    customer_name VARCHAR(100) NOT NULL,
    phone         VARCHAR(15) NOT NULL,
    city          VARCHAR(50) NOT NULL
);

-- Restaurant details
CREATE TABLE restaurants (
    restaurant_id   INT AUTO_INCREMENT PRIMARY KEY,
    restaurant_name VARCHAR(100) NOT NULL,
    city            VARCHAR(50) NOT NULL
);

-- Dishes offered by each restaurant
CREATE TABLE menu_items (
    item_id       INT AUTO_INCREMENT PRIMARY KEY,
    restaurant_id INT NOT NULL,
    item_name     VARCHAR(100) NOT NULL,
    price         DECIMAL(10, 2) NOT NULL,
    CONSTRAINT fk_menu_restaurant
        FOREIGN KEY (restaurant_id) REFERENCES restaurants(restaurant_id)
);

-- Customer orders
CREATE TABLE orders (
    order_id      INT AUTO_INCREMENT PRIMARY KEY,
    customer_id   INT NOT NULL,
    restaurant_id INT NOT NULL,
    order_date    DATE NOT NULL,
    status        VARCHAR(30) NOT NULL,
    total_amount  DECIMAL(10, 2) NOT NULL,
    CONSTRAINT fk_order_cust
        FOREIGN KEY (customer_id) REFERENCES customers(customer_id),
    CONSTRAINT fk_order_rest
        FOREIGN KEY (restaurant_id) REFERENCES restaurants(restaurant_id)
);

-- Items inside each order (composite primary key)
CREATE TABLE order_items (
    order_id INT NOT NULL,
    item_id  INT NOT NULL,
    quantity INT NOT NULL,
    PRIMARY KEY (order_id, item_id),
    CONSTRAINT fk_oi_order
        FOREIGN KEY (order_id) REFERENCES orders(order_id),
    CONSTRAINT fk_oi_item
        FOREIGN KEY (item_id) REFERENCES menu_items(item_id)
);

-- One payment per order (UNIQUE enforces 1:1)
CREATE TABLE payments (
    payment_id     INT AUTO_INCREMENT PRIMARY KEY,
    order_id       INT NOT NULL UNIQUE,
    payment_method VARCHAR(40) NOT NULL,
    payment_status VARCHAR(40) NOT NULL,
    amount         DECIMAL(10, 2) NOT NULL,
    CONSTRAINT fk_pay_order
        FOREIGN KEY (order_id) REFERENCES orders(order_id)
);

-- Insert sample records
INSERT INTO customers (customer_name, phone, city) VALUES
    ('Karan Patel', '9811122233', 'Pune'),
    ('Neha Kulkarni', '9822233344', 'Chennai'),
    ('Arjun Reddy', '9833344455', 'Pune');

INSERT INTO restaurants (restaurant_name, city) VALUES
    ('Dosa Corner', 'Chennai'),
    ('Burger Barn', 'Pune');

INSERT INTO menu_items (restaurant_id, item_name, price) VALUES
    (1, 'Masala Dosa', 120.00),
    (1, 'Filter Coffee', 60.00),
    (2, 'Cheese Burger', 210.00),
    (2, 'Loaded Fries', 150.00);

INSERT INTO orders (customer_id, restaurant_id, order_date, status, total_amount) VALUES
    (1, 2, '2026-12-11', 'DELIVERED', 360.00),
    (2, 1, '2026-12-13', 'ON_THE_WAY', 180.00),
    (3, 2, '2026-12-14', 'PLACED', 210.00);

INSERT INTO order_items (order_id, item_id, quantity) VALUES
    (1, 3, 1),
    (1, 4, 1),
    (2, 1, 1),
    (2, 2, 1),
    (3, 3, 1);

INSERT INTO payments (order_id, payment_method, payment_status, amount) VALUES
    (1, 'UPI', 'COMPLETED', 360.00),
    (2, 'WALLET', 'COMPLETED', 180.00),
    (3, 'COD', 'PENDING', 210.00);

-- Practice queries

-- Customers located in Pune
SELECT customer_name, phone
FROM customers
WHERE city = 'Pune';

-- Menu items priced from 100 to 200
SELECT item_name, price
FROM menu_items
WHERE price BETWEEN 100.00 AND 200.00;

-- Search dishes containing Burger or Dosa
SELECT item_name, price
FROM menu_items
WHERE item_name LIKE '%Burger%' OR item_name LIKE '%Dosa%';

-- Orders matching active statuses
SELECT order_id, status, total_amount
FROM orders
WHERE status IN ('PLACED', 'ON_THE_WAY');

-- Mark order 3 as delivered
UPDATE orders
SET status = 'DELIVERED'
WHERE order_id = 3;

-- Full summary joining customers, restaurants, orders, and payments
SELECT c.customer_name, r.restaurant_name, o.status, p.payment_method, o.total_amount
FROM orders o
JOIN customers c ON o.customer_id = c.customer_id
JOIN restaurants r ON o.restaurant_id = r.restaurant_id
JOIN payments p ON o.order_id = p.order_id;