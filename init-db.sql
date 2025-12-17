-- =============================================
-- SQL скрипт для инициализации базы данных
-- shop-online-repository
-- =============================================

-- Создание таблицы пользователей
CREATE TABLE IF NOT EXISTS users (
    id SERIAL PRIMARY KEY,
    email VARCHAR(255) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    role VARCHAR(50) NOT NULL
);

-- Создание таблицы продуктов
CREATE TABLE IF NOT EXISTS product (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    description TEXT,
    price DECIMAL(19, 2) NOT NULL
);

-- Создание таблицы заказов
CREATE TABLE IF NOT EXISTS orders (
    id BIGSERIAL PRIMARY KEY,
    created_at TIMESTAMP NOT NULL,
    status VARCHAR(50) NOT NULL,
    client_id INTEGER NOT NULL REFERENCES users(id)
);

-- Создание таблицы связи заказ-продукт
CREATE TABLE IF NOT EXISTS order_product (
    id BIGSERIAL PRIMARY KEY,
    order_id BIGINT NOT NULL REFERENCES orders(id) ON DELETE CASCADE,
    product_id BIGINT NOT NULL REFERENCES product(id),
    quantity INTEGER NOT NULL
);

-- =============================================
-- Тестовые данные
-- =============================================

-- Пользователи (пароли закодированы BCrypt: "password" -> "$2a$10$...")
-- Для тестов используйте пароль: password
INSERT INTO users (email, password, role) VALUES
    ('admin@shop.com', '$2a$10$qeS0HEh7urweMojsnwNAR.vcXJeXR1UcMRZ2WcGQl9YeuspUdgF.q', 'ADMIN'),
    ('user@shop.com', '$2a$10$qeS0HEh7urweMojsnwNAR.vcXJeXR1UcMRZ2WcGQl9YeuspUdgF.q', 'USER'),
    ('ivan@mail.ru', '$2a$10$qeS0HEh7urweMojsnwNAR.vcXJeXR1UcMRZ2WcGQl9YeuspUdgF.q', 'USER'),
    ('anna@gmail.com', '$2a$10$qeS0HEh7urweMojsnwNAR.vcXJeXR1UcMRZ2WcGQl9YeuspUdgF.q', 'USER')
ON CONFLICT (email) DO NOTHING;

-- Продукты
INSERT INTO product (name, description, price) VALUES
    ('iPhone 15 Pro', 'Смартфон Apple iPhone 15 Pro 256GB, титановый корпус', 129990.00),
    ('MacBook Air M3', 'Ноутбук Apple MacBook Air 13" M3 8GB/256GB', 109990.00),
    ('Samsung Galaxy S24', 'Смартфон Samsung Galaxy S24 Ultra 256GB', 99990.00),
    ('Sony WH-1000XM5', 'Беспроводные наушники с шумоподавлением', 29990.00),
    ('iPad Pro 12.9', 'Планшет Apple iPad Pro 12.9" M2 256GB Wi-Fi', 99990.00),
    ('AirPods Pro 2', 'Беспроводные наушники Apple AirPods Pro 2-го поколения', 24990.00),
    ('Apple Watch Ultra 2', 'Умные часы Apple Watch Ultra 2 GPS + Cellular', 79990.00),
    ('Xiaomi Robot Vacuum', 'Робот-пылесос Xiaomi Robot Vacuum X10+', 44990.00),
    ('LG OLED TV 55"', 'Телевизор LG OLED55C3 55" 4K UHD Smart TV', 129990.00),
    ('PlayStation 5', 'Игровая консоль Sony PlayStation 5 Digital Edition', 49990.00);

-- Заказы
INSERT INTO orders (created_at, status, client_id) VALUES
    ('2025-01-15 10:30:00', 'CLOSED', 2),
    ('2025-02-20 14:45:00', 'OPEN', 2),
    ('2025-03-10 09:15:00', 'CANCELED', 3),
    ('2025-04-05 16:20:00', 'OPEN', 3),
    ('2025-05-12 11:00:00', 'CLOSED', 4);

-- Позиции заказов (связь заказ-продукт)
INSERT INTO order_product (order_id, product_id, quantity) VALUES
    -- Заказ 1 (user@shop.com - закрыт)
    (1, 1, 1),  -- iPhone 15 Pro x1
    (1, 6, 1),  -- AirPods Pro 2 x1
    -- Заказ 2 (user@shop.com - открыт)
    (2, 2, 1),  -- MacBook Air M3 x1
    (2, 4, 2),  -- Sony WH-1000XM5 x2
    -- Заказ 3 (ivan@mail.ru - отменен)
    (3, 3, 1),  -- Samsung Galaxy S24 x1
    -- Заказ 4 (ivan@mail.ru - открыт)
    (4, 5, 1),  -- iPad Pro 12.9 x1
    (4, 7, 1),  -- Apple Watch Ultra 2 x1
    -- Заказ 5 (anna@gmail.com - закрыт)
    (5, 9, 1),  -- LG OLED TV x1
    (5, 10, 1); -- PlayStation 5 x1

-- =============================================
-- Готово! Данные успешно загружены
-- =============================================


