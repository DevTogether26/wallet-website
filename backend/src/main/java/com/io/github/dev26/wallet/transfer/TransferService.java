package com.io.github.dev26.wallet.transfer;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.io.github.dev26.wallet.account.AccountRepository;
import com.io.github.dev26.wallet.account.model.Account;
import com.io.github.dev26.wallet.ledger.LedgerEntryRepository;



@Service
public class TransferService {
    private final TransferRepository transferRepository;
    private final LedgerEntryRepository ledgerEntryRepository;
    private final AccountRepository accountRepository;

    public TransferService(
            TransferRepository transferRepository,
            LedgerEntryRepository ledgerEntryRepository,
            AccountRepository accountRepository) {
        this.transferRepository = transferRepository;
        this.ledgerEntryRepository = ledgerEntryRepository;
        this.accountRepository = accountRepository;
    }

    @Transactional
    public TransferResponse transfer(Long userId, TransferRequest request) {

        Account fromAccount = accountRepository.findById(request.fromAccountId())
                .orElseThrow(() -> new RuntimeException("查無此帳戶，請重新填轉出戶。"));
        Account toAccount = accountRepository.findById(request.toAccountId())
                .orElseThrow(() -> new RuntimeException("查無此帳戶，請重新填轉入戶。"));

        fromAccount.withdraw(request.amount());
        toAccount.deposit(request.amount());

        accountRepository.saveAndFlush(fromAccount);
        accountRepository.saveAndFlush(toAccount);

        Transfer result = new Transfer(request.idempotencyKey(), fromAccount.getId(), toAccount.getId(),
                request.amount());

        transferRepository.save(result);

        return TransferResponse.of(result, false);
    }
}
