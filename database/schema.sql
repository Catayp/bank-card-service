
CREATE DATABASE IF NOT EXISTS bank_card_db;
USE bank_card_db;

CREATE TABLE IF NOT EXISTS cards (
    card_id VARCHAR(16) PRIMARY KEY,
    product_id VARCHAR(6) NOT NULL,
    holder_name VARCHAR(100) NOT NULL,
    expiration_date DATE NOT NULL,
    balance DECIMAL(15, 2) NOT NULL DEFAULT 0.00,
    active BOOLEAN NOT NULL DEFAULT FALSE,
    blocked BOOLEAN NOT NULL DEFAULT FALSE,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_product_id (product_id),
    INDEX idx_active (active),
    INDEX idx_blocked (blocked)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS transactions (
    transaction_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    card_id VARCHAR(16) NOT NULL,
    amount DECIMAL(15, 2) NOT NULL,
    transaction_date TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    cancelled BOOLEAN NOT NULL DEFAULT FALSE,
    cancelled_at TIMESTAMP NULL,
    INDEX idx_card_id (card_id),
    INDEX idx_transaction_date (transaction_date),
    INDEX idx_cancelled (cancelled),
    CONSTRAINT fk_transaction_card FOREIGN KEY (card_id) REFERENCES cards(card_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
