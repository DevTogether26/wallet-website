package com.io.github.dev26.wallet.account.model;

import java.math.BigDecimal;

/**
 * Account summary exposed to other modules (return type of {@link #listAccounts}).
 */

public record AccountSummary(long id, String name, BigDecimal balance) {

    public static AccountSummary from(Account account) {
        return new AccountSummary(account.getId(), account.getName(), account.getBalance());
    }
}
