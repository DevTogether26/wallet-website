package com.io.github.dev26.wallet.account;

import java.math.BigDecimal;
import java.util.List;


import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.io.github.dev26.wallet.account.model.Account;
import com.io.github.dev26.wallet.account.model.AccountSummary;
import com.io.github.dev26.wallet.account.model.ModuleTradeTypeD;
import com.io.github.dev26.wallet.account.model.ModuleTradeTypeW;
import com.io.github.dev26.wallet.auth.security.CurrentUser;
import com.io.github.dev26.wallet.ledger.EntryDirection;
import com.io.github.dev26.wallet.ledger.LedgerEntry;
import com.io.github.dev26.wallet.ledger.LedgerEntryRepository;
import com.io.github.dev26.wallet.ledger.RefType;
import com.io.github.dev26.wallet.transfer.Transfer;
import com.io.github.dev26.wallet.transfer.TransferRepository;

@Service
public class AccountServiceImpl implements AccountService {

    private final AccountRepository accountRepository;
    private final TransferRepository transferRepository;
    private final LedgerEntryRepository ledgerEntryRepository;

    public AccountServiceImpl(AccountRepository accountRepository, TransferRepository transferRepository,
            LedgerEntryRepository ledgerEntryRepository) {
        this.accountRepository = accountRepository;
        this.transferRepository = transferRepository;
        this.ledgerEntryRepository = ledgerEntryRepository;
    }

    @Override
    @Transactional
    public void withdraw(Long accountId, BigDecimal amount, ModuleTradeTypeW mType, String refId) { 
        RefType refType = mType.toRefType();       
        apply(accountId, amount, refType, refId, EntryDirection.WITHDRAW);
    }

    @Override
    @Transactional
    public void deposit(Long accountId, BigDecimal amount, ModuleTradeTypeD mType, String refId) {
        RefType refType = mType.toRefType();
        apply(accountId, amount, refType, refId, EntryDirection.DEPOSIT);
    }

    private void apply(Long accountId, BigDecimal amount, RefType refType, String refId, EntryDirection direction) {

        Account systemAccount = accountRepository.findById(1L)
                .orElseThrow(() -> new RuntimeException("找不到 SYSTEM 帳戶，請確認 Flyway 的 V1 種子資料已套用"));

        Account userAccount = accountRepository.findByUserIdAndId(CurrentUser.id(), accountId)
        .orElseThrow(() -> new RuntimeException("此帳戶不存在"));

        boolean userPays = (direction == EntryDirection.WITHDRAW);
        Account fromAccount = userPays ? userAccount : systemAccount;
        Account toAccount = userPays ? systemAccount : userAccount;

  
        if (amount == null || amount.signum() <= 0) { 
            throw new RuntimeException("金額必須大於 0");
        }
        
        if (amount.scale() > 2) { 
            throw new RuntimeException("金額最多 2 位小數");
        }
        
        if (amount.precision() - amount.scale() > 13) { 
            throw new RuntimeException("金額過大");
        }
        if (refId == null || refId.isBlank() || refId.length() > 64) {
            throw new RuntimeException("refId 不可空白不可為null，且最長 64 字");
        };

        
        fromAccount.withdraw(amount);
        toAccount.deposit(amount);

        Transfer transfer = new Transfer(refId, fromAccount.getId(), toAccount.getId(), amount);
        transferRepository.save(transfer);

        LedgerEntry ledgerF = new LedgerEntry(
                transfer.getId(), 
                transfer.getTransferNo(), 
                fromAccount.getUserId(), 
                EntryDirection.WITHDRAW, 
                amount, 
                fromAccount.getBalance(), 
                refType, 
                refId);

        LedgerEntry ledgerT = new LedgerEntry(
                transfer.getId(), 
                transfer.getTransferNo(), 
                toAccount.getUserId(), 
                EntryDirection.DEPOSIT, 
                amount, 
                toAccount.getBalance(), 
                refType, 
                refId);
        ledgerEntryRepository.save(ledgerF);
        ledgerEntryRepository.save(ledgerT);
    }



    @Override
    @Transactional(readOnly = true)
    public BigDecimal getBalance(Long accountId) {
        return accountRepository.findByUserIdAndId(CurrentUser.id(), accountId)
                .orElseThrow(() -> new RuntimeException("查無此帳戶"))
                .getBalance();    
    }


    @Override
    @Transactional(readOnly = true)
    public List<AccountSummary> listAccounts() {
        return accountRepository.findSummariesByUserIdOrderByIdAsc(CurrentUser.id());
    }
}
