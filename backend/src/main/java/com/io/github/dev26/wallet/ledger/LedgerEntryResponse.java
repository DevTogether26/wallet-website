package com.io.github.dev26.wallet.ledger;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record LedgerEntryResponse(
        Long entryId,
        RefType refType, 
        String refId,    
        String transferNo,  
        EntryDirection direction,
        BigDecimal amount,
        BigDecimal balanceAfter,
        LocalDateTime createdAt
) {
    public static LedgerEntryResponse from(LedgerEntry e) {
        return new LedgerEntryResponse(e.getId(), e.getRefType(), e.getRefId(), e.getTransferNo(),
                e.getDirection(), e.getAmount(), e.getBalanceAfter(), e.getCreatedAt());
    }
}
