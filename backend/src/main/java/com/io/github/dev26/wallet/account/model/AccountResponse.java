package com.io.github.dev26.wallet.account.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;


public record AccountResponse(
        Long id,
        String name,
        BigDecimal balance,
        AccountStatus status,
        LocalDateTime createdAt
) { 
    public static AccountResponse from(Account a) {
        return new AccountResponse(a.getId(), a.getName(), a.getBalance(), a.getStatus(), a.getCreatedAt());
    }
}
