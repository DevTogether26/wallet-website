package com.io.github.dev26.wallet.transfer;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * DTO：轉帳結果。
 * replayed = true 表此次是一般查詢結果之回應，只回傳上次的結果，沒有再次轉帳。
 */
public record TransferResponse(
        String transferNo,
        TransferStatus status,
        Long fromAccountId,
        Long toAccountId,
        BigDecimal amount,
        LocalDateTime createdAt,
        boolean replayed
) {
    public static TransferResponse of(Transfer t, boolean replayed) {
        return new TransferResponse(t.getTransferNo(), t.getStatus(), t.getFromAccountId(),
                t.getToAccountId(), t.getAmount(), t.getCreatedAt(), replayed);
    }
}

