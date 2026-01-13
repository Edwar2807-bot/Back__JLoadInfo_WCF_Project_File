CREATE USER 'repl_user'@'%' IDENTIFIED WITH mysql_native_password BY 'repl_password123';
GRANT REPLICATION SLAVE ON *.* TO 'repl_user'@'%';
FLUSH PRIVILEGES;

-- Crear la tabla
USE file_service_db;

CREATE TABLE IF NOT EXISTS file_documents (
                                              id BIGINT AUTO_INCREMENT PRIMARY KEY,
                                              uuid VARCHAR(36) NOT NULL UNIQUE,
    file_name VARCHAR(255) NOT NULL,
    original_name VARCHAR(255) NOT NULL,
    content_type VARCHAR(100) NOT NULL,
    file_size BIGINT NOT NULL,
    file_extension VARCHAR(20),
    file_data LONGBLOB NOT NULL,
    user_id VARCHAR(100) NOT NULL,
    username VARCHAR(100) NOT NULL,
    user_email VARCHAR(255),
    file_hash VARCHAR(64) NULL,
    hash_generated_at TIMESTAMP NULL,
    additional_metadata JSON,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_uuid (uuid),
    INDEX idx_user_id (user_id),
    INDEX idx_file_hash (file_hash)
    ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;