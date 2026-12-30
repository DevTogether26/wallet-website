package com.io.github.dev26.wallet.account;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.io.github.dev26.wallet.account.model.Account;
import com.io.github.dev26.wallet.account.model.AccountResponse;

/**
 * (for 錢包頁功能）帳戶功能：開戶、列帳戶、查餘額、查交易明細。
 */

@Service
public class AccountManagementService {

    private final AccountRepository accountRepository;

    public AccountManagementService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    // 開戶
    public AccountResponse open(Long userId, String name) {
        if (accountRepository.existsByUserIdAndName(userId, name)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "帳戶名稱已存在");
        }
        try {
            Account saved = accountRepository.saveAndFlush(Account.open(userId, name));
            return AccountResponse.from(saved);
        } catch (Exception e) {
            throw new RuntimeException("開戶失敗", e);
        }
        
    }

    // 列出這位使用者的所有帳戶給前端。readOnly = true：只讀交易，防止誤寫。
    @Transactional(readOnly = true)
    public List<AccountResponse> list(Long userId) {
        return accountRepository.findByUserIdOrderByIdAsc(userId)
                .stream()
                .map(AccountResponse::from)
                .toList();
    }
}

