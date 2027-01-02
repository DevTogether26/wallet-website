package com.io.github.dev26.wallet.account;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.io.github.dev26.wallet.account.model.Account;
import com.io.github.dev26.wallet.account.model.AccountSummary;

public interface AccountRepository extends JpaRepository<Account, Long> {
    // 透過使用者 ID 查詢此使用者的所有帳戶
    List<Account> findByUserIdOrderByIdAsc(Long userId);

    // 開戶時檢查此使用者是否已有同名帳戶
    boolean existsByUserIdAndName(Long userId, String name);

    // 查詢某位使用者的某個帳戶
    Optional<Account> findByUserIdAndId(Long userId, Long id);

    // 提供其他模組可查詢當前使用者的所有帳戶
    List<AccountSummary> findSummariesByUserIdOrderByIdAsc(Long userId);
}
