package com.io.github.dev26.wallet.ledger;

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
import jakarta.persistence.Table;

@Entity
@Table(name = "ledger_entry")
public class LedgerEntry {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
   
    @Column(name = "transfer_id", nullable = false, updatable = false)
    private Long transferId;

    @Column(name = "transfer_no", nullable = false, updatable = false, length = 36)
    private String transferNo;

    @Column(name = "account_id", nullable = false, updatable = false)
    private Long accountId;

    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.VARCHAR)
    @Column(nullable = false, updatable = false, length = 10)
    private EntryDirection direction;

    @Column(nullable = false, updatable = false, precision = 15, scale = 2)
    private BigDecimal amount;

    @Column(name = "balance_after", nullable = false, updatable = false, precision = 15, scale = 2)
    private BigDecimal balanceAfter;

    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.VARCHAR)
    @Column(name = "ref_type", nullable = false, updatable = false, length = 30)
    private RefType refType;

    // 來源單據編號。 組員模組端 = 組員傳入的單號； Transfer端 = 前端請求的冪等Key
    @Column(name = "ref_id", nullable = false, updatable = false, length = 64)
    private String refId;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    protected LedgerEntry() {
    }

    public LedgerEntry(Long transferId, String transferNo, Long accountId, EntryDirection direction,
                       BigDecimal amount, BigDecimal balanceAfter, RefType refType, String refId) {
        this.transferId = transferId;
        this.transferNo = transferNo;
        this.accountId = accountId;
        this.direction = direction;
        this.amount = amount;
        this.balanceAfter = balanceAfter;
        this.refType = refType;
        this.refId = refId;
        this.createdAt = LocalDateTime.now();
    }

    public Long getId() { return id; }
    public Long getTransferId() { return transferId; }
    public String getTransferNo() { return transferNo; }
    public Long getAccountId() { return accountId; }
    public EntryDirection getDirection() { return direction; }
    public BigDecimal getAmount() { return amount; }
    public BigDecimal getBalanceAfter() { return balanceAfter; }
    public RefType getRefType() { return refType; }
    public String getRefId() { return refId; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}

