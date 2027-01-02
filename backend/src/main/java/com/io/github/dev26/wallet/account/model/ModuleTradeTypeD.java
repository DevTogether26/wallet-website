package com.io.github.dev26.wallet.account.model;

import com.io.github.dev26.wallet.ledger.RefType;

public enum ModuleTradeTypeD {
    STOCK_SELL(RefType.STOCK_SELL),
    HOUSE_SALE(RefType.HOUSE_SALE);

    private final RefType refType;

    ModuleTradeTypeD(RefType refType) {
        this.refType = refType;
    }

    public RefType toRefType() {
        return refType;
    }
}
