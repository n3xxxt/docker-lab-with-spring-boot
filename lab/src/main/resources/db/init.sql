-- Создание таблицы users
CREATE TABLE IF NOT EXISTS users (
                                     user_id BIGSERIAL PRIMARY KEY,
                                     username VARCHAR(50) NOT NULL UNIQUE,
                                     password_hash VARCHAR(255) NOT NULL,
                                     created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                                     updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Создание таблицы weapons
CREATE TABLE IF NOT EXISTS weapons (
                                       weapon_id BIGSERIAL PRIMARY KEY,
                                       user_id BIGINT NOT NULL,
                                       weapon_type VARCHAR(100) NOT NULL,
                                       serial_number VARCHAR(50) NOT NULL UNIQUE,
                                       caliber VARCHAR(20) NOT NULL,
                                       status VARCHAR(50) NOT NULL DEFAULT 'ACTIVE',
                                       notes TEXT,
                                       created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                                       updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    -- Внешний ключ на таблицу users
                                       CONSTRAINT fk_weapon_user
                                           FOREIGN KEY (user_id)
                                               REFERENCES users(user_id)
                                               ON DELETE CASCADE
);