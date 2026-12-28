-- CRUD (List, Range & Pattern Filters): IN, NOT IN, BETWEEN, and LIKE

CREATE TABLE gadgets (
    id       INT PRIMARY KEY,
    name     VARCHAR(100),
    company  VARCHAR(50),
    price    DECIMAL(10, 2)
);

INSERT INTO gadgets VALUES
    (1, 'Galaxy Watch', 'Samsung', 240.00),
    (2, 'Galaxy Buds', 'Samsung', 130.00),
    (3, 'iPad Air', 'Apple', 599.00),
    (4, 'Pixel Phone', 'Google', 699.00),
    (5, 'Mi Band', 'Xiaomi', 45.00),
    (6, 'Smart Lamp', 'HP', 35.00);

-- IN: check if company matches any listed item
SELECT name, company, price
FROM gadgets
WHERE company IN ('Apple', 'Google');

-- NOT IN: skip specific companies
SELECT name, company
FROM gadgets
WHERE company NOT IN ('Xiaomi', 'HP');

-- BETWEEN: values inside an inclusive price range
SELECT name, price
FROM gadgets
WHERE price BETWEEN 100.00 AND 600.00;

-- LIKE with '%' matches any number of characters
SELECT name, price
FROM gadgets
WHERE name LIKE 'Galaxy%';

SELECT name, price
FROM gadgets
WHERE name LIKE '%Band%';

-- LIKE with '_' matches a single character (2-letter company name)
SELECT name, company
FROM gadgets
WHERE company LIKE '__';
