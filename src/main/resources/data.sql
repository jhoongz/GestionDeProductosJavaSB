-- =========================
-- PRODUCTS
-- =========================
INSERT INTO product (name, category, stock, price)
VALUES
    ('Mouse Logitech', 'Electronica', 50, 15000),
    ('Teclado Redragon', 'Electronica', 30, 35000),
    ('Monitor Samsung 24"', 'Electronica', 20, 180000),
    ('Auriculares HyperX', 'Electronica', 40, 55000);

-- =========================
-- CUSTOMERS
-- =========================
INSERT INTO customer (first_name, last_name, email, address, phone, created_at)
VALUES
    ('Juan', 'Perez', 'juan.perez@gmail.com', 'Av. Siempre Viva 742', '11-5555-1234', CURRENT_DATE),
    ('Ana', 'Gomez', 'ana.gomez@gmail.com', 'Calle Falsa 123', '11-2222-3333', CURRENT_DATE);

-- =========================
-- ORDERS
-- =========================
INSERT INTO orders (order_date, status, total, customer_id)
VALUES
    (CURRENT_DATE, 'PENDING', 50000, 1),
    (CURRENT_DATE, 'PAID', 235000, 2);

-- =========================
-- ORDER ITEMS
-- =========================
INSERT INTO order_item (quantity, unit_price, subtotal, product_id, order_id)
VALUES
-- Order 1 (Juan)
(1, 15000, 15000, 1, 1), -- Mouse
(1, 35000, 35000, 2, 1), -- Teclado

-- Order 2 (Ana)
(1, 180000, 180000, 3, 2), -- Monitor
(1, 55000, 55000, 4, 2); -- Auriculares