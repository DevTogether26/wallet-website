package com.io.github.dev26.wallet.account.model;

import com.io.github.dev26.wallet.ledger.RefType;

public enum ModuleTradeTypeW {
    STOCK_BUY(RefType.STOCK_BUY),    
    MORTGAGE_PAYMENT(RefType.MORTGAGE_PAYMENT);

    private final RefType refType;

    ModuleTradeTypeW(RefType refType) {
        this.refType = refType;
    }

    public RefType toRefType() {
        return refType;
    }
}
