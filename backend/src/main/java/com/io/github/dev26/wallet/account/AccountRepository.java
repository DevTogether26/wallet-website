package com.io.github.dev26.wallet.account;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.io.github.dev26.wallet.account.model.Account;

public interface AccountRepository extends JpaRepository<Account, Long> {
    // 透過使用者 ID 查詢此使用者的所有帳戶
    List<Account> findByUserIdOrderByIdAsc(Long userId);

    // 開戶時檢查此使用者是否已有同名帳戶
    boolean existsByUserIdAndName(Long userId, String name);
}
