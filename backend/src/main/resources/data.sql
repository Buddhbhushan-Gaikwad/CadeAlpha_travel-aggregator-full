-- ===============================================
-- Create Tables
-- ===============================================

CREATE TABLE IF NOT EXISTS provider (
  provider_id BIGINT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(255),
  type VARCHAR(50),
  rating DOUBLE,
  website_url VARCHAR(255),
  is_partnered BOOLEAN
);

CREATE TABLE IF NOT EXISTS users (
    user_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255),
    email VARCHAR(255) UNIQUE,
    password VARCHAR(255)
);

CREATE TABLE IF NOT EXISTS booking (
    booking_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL,
    provider_id BIGINT NOT NULL,
    from_city VARCHAR(100),
    to_city VARCHAR(100),
    mode VARCHAR(50),
    date DATE,
    price DOUBLE,
    FOREIGN KEY (user_id) REFERENCES users(user_id),
    FOREIGN KEY (provider_id) REFERENCES provider(provider_id)
);

-- ===============================================
-- Insert Dummy Providers
-- ===============================================

INSERT INTO provider (name, type, rating, website_url, is_partnered)
VALUES
('eTravos', 'bus', 4.5, 'https://www.etravos.com', TRUE),
('Trawex', 'bus/flight', 4.2, 'https://www.trawex.com', TRUE),
('RedBus', 'bus', 4.4, 'https://www.redbus.in', TRUE),
('IRCTC', 'train', 4.1, 'https://www.irctc.co.in', TRUE);

-- ===============================================
-- Insert Dummy Users
-- ===============================================

INSERT INTO users (name, email, password)
VALUES
('Sushant', 'sushant@gmail.com', 'pass123'),
('Ravi', 'ravi@gmail.com', 'pass456');

-- ===============================================
-- Insert Dummy Bookings
-- ===============================================

INSERT INTO booking (user_id, provider_id, from_city, to_city, mode, date, price)
VALUES
(1, 1, 'Mumbai', 'Pune', 'bus', '2025-10-15', 450.00),
(2, 3, 'Delhi', 'Jaipur', 'train', '2025-11-02', 600.00);
