package com.io.github.dev26.wallet.account.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Account {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_id", nullable = false, updatable = false)
    private Long userId;

    @Column(nullable = false, length = 50)
    private String name;

    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal balance;

    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.VARCHAR)
    @Column(nullable = false)
    private AccountStatus status;

    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.VARCHAR)
    @Column(name = "account_type", nullable = false, updatable = false)
    private AccountType type;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    protected Account() {
    }

    // 開新帳戶。餘額固定從 0 開始，使用者無法指定。
    public static Account open(Long userId, String name) {
        Account account = new Account();
        account.userId = userId;
        account.name = name;
        account.balance = BigDecimal.ZERO;
        account.status = AccountStatus.ACTIVE;
        account.type = AccountType.USER; // 使用者只能開 USER 帳戶；SYSTEM 只存在於種子資料
        account.createdAt = LocalDateTime.now();
        return account;
    }

    // 扣款與入帳直接算金額是小型模擬，實務上是提出扣款入帳請求給另一個金融系統。
    // 扣款
    public void withdraw(BigDecimal amount) {
        if (amount == null || amount.signum() <= 0) {
            throw new RuntimeException("金額必須大於 0");
        }
        if ((this.type != AccountType.SYSTEM) && this.balance.compareTo(amount) < 0) {
            throw new RuntimeException("餘額不足，扣款失敗");
        }
        this.balance = this.balance.subtract(amount);
    }

    // 入帳
    public void deposit(BigDecimal amount) {
        this.balance = this.balance.add(amount);
    }

    public void setName(String name) {
        this.name = name;
    }

    public Long getId() {
        return id;
    }

    public Long getUserId() {
        return userId;
    }

    public String getName() {
        return name;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public AccountStatus getStatus() {
        return status;
    }

    public AccountType getType() {
        return type;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

}
