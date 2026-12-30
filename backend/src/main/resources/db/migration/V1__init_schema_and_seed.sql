CREATE TABLE app_user (
    id             BIGINT       NOT NULL AUTO_INCREMENT PRIMARY KEY,
    username       VARCHAR(30)  NOT NULL,
    password_hash  VARCHAR(100) NOT NULL,  
    created_at     DATETIME(6)  NOT NULL,
    CONSTRAINT uk_app_user_username UNIQUE (username)
) ;

CREATE TABLE account (
    id            BIGINT        NOT NULL AUTO_INCREMENT PRIMARY KEY,
    user_id       BIGINT        NOT NULL,
    name          VARCHAR(50)   NOT NULL,
    balance       DECIMAL(15,2) NOT NULL,
    status        VARCHAR(20)   NOT NULL DEFAULT 'ACTIVE',
    account_type  VARCHAR(20)   NOT NULL DEFAULT 'USER',
    created_at    DATETIME(6)   NOT NULL,
    CONSTRAINT fk_account_user        FOREIGN KEY (user_id) REFERENCES app_user (id),
    CONSTRAINT chk_account_status     CHECK (status IN ('ACTIVE', 'FROZEN')),
    CONSTRAINT chk_account_type       CHECK (account_type IN ('USER', 'SYSTEM')),
    CONSTRAINT chk_account_balance    CHECK (account_type = 'SYSTEM' OR balance >= 0),
    CONSTRAINT uk_account_user_name   UNIQUE (user_id, name),
    INDEX idx_account_user (user_id),
    INDEX idx_account_type (account_type)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;


INSERT INTO app_user (id, username, password_hash, created_at) VALUES
    (1, 'system', '!no-login', NOW(6));
    
INSERT INTO account (id, user_id, name, balance, status, account_type, created_at) VALUES
    (1, 1, 'SYSTEM',     0.00, 'ACTIVE', 'SYSTEM',  NOW(6));

-- test data
INSERT INTO app_user (id, username, password_hash, created_at) VALUES
    (2, 'demo',   '$2b$10$LCaFDmXjF1qTxujaxSfmSef6uYIfM/dT4Wti/beK1gt66yP8IuTLe', NOW(6)),
    (3, 'guest',  '$2b$10$LCaFDmXjF1qTxujaxSfmSef6uYIfM/dT4Wti/beK1gt66yP8IuTLe', NOW(6));

INSERT INTO account (id, user_id, name, balance, status, account_type, created_at) VALUES
    (2, 2, '活存帳戶',     0.00, 'ACTIVE', 'USER',  NOW(6)),
    (3, 2, '證券交割戶',  0.00, 'ACTIVE', 'USER',  NOW(6)),
    (4, 2, '房貸扣款戶',   0.00, 'ACTIVE', 'USER',  NOW(6)),
    (5, 3, '訪客活存',      0.00, 'ACTIVE', 'USER',  NOW(6));