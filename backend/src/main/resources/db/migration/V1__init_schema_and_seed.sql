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

CREATE TABLE transfer (
    id               BIGINT        NOT NULL AUTO_INCREMENT PRIMARY KEY,
    transfer_no      VARCHAR(36)   NOT NULL,   -- 對外的交易序號（UUID，由 Java 產生），不讓外界看到自增 id
    idempotency_key  VARCHAR(64)   NOT NULL,   -- 使用者轉帳：前端傳來的冪等 Key
    from_account_id  BIGINT        NOT NULL,
    to_account_id    BIGINT        NOT NULL,
    amount           DECIMAL(15,2) NOT NULL,
    status           VARCHAR(20)   NOT NULL,
    created_at       DATETIME(6)   NOT NULL,
    CONSTRAINT uk_transfer_no      UNIQUE (transfer_no),
    CONSTRAINT uk_transfer_idem    UNIQUE (from_account_id, idempotency_key),
    CONSTRAINT fk_transfer_from    FOREIGN KEY (from_account_id) REFERENCES account (id),
    CONSTRAINT fk_transfer_to      FOREIGN KEY (to_account_id)   REFERENCES account (id),
    CONSTRAINT chk_transfer_amount   CHECK (amount > 0),
    CONSTRAINT chk_transfer_accounts CHECK (from_account_id <> to_account_id),
    CONSTRAINT chk_transfer_status   CHECK (status IN ('SUCCESS'))
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE ledger_entry (
    id             BIGINT        NOT NULL AUTO_INCREMENT PRIMARY KEY,
    transfer_id    BIGINT        NOT NULL,
    transfer_no    VARCHAR(36)   NOT NULL,   -- 刻意重複存一份，查明細時不用 JOIN
    account_id     BIGINT        NOT NULL,
    direction      VARCHAR(10)   NOT NULL,
    amount         DECIMAL(15,2) NOT NULL,   -- 一律正數，方向看 direction
    balance_after  DECIMAL(15,2) NOT NULL,   -- 這筆分錄生效後的帳戶餘額（像存摺的結餘欄）
    ref_type       VARCHAR(30)   NOT NULL,
    ref_id         VARCHAR(64)   NOT NULL,
    created_at     DATETIME(6)   NOT NULL,
    CONSTRAINT fk_ledger_transfer  FOREIGN KEY (transfer_id) REFERENCES transfer (id),
    CONSTRAINT fk_ledger_account   FOREIGN KEY (account_id)  REFERENCES account (id),
    CONSTRAINT chk_ledger_direction CHECK (direction IN ('WITHDRAW', 'DEPOSIT')),
    CONSTRAINT chk_ledger_amount    CHECK (amount > 0),
    CONSTRAINT uk_ledger_idem UNIQUE (account_id, ref_type, ref_id, direction),
    INDEX idx_ledger_account (account_id, id),
    INDEX idx_ledger_ref_type (ref_type)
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