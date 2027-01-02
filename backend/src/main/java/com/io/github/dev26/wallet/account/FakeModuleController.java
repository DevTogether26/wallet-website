package com.io.github.dev26.wallet.account;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.io.github.dev26.wallet.account.model.AccountSummary;
import com.io.github.dev26.wallet.account.model.ModuleTradeTypeD;
import com.io.github.dev26.wallet.account.model.ModuleTradeTypeW;

@RestController
@RequestMapping("/api/test")
public class FakeModuleController {

    private final AccountService accountService; 

    public FakeModuleController(AccountService accountService) {
        this.accountService = accountService;
    }

    @GetMapping("/accounts")
    public List<AccountSummary> list() {
        return accountService.listAccounts();
    }

    @PostMapping("/withdraw")
    public BigDecimal withdraw(@RequestParam Long accountId, @RequestParam BigDecimal amount,
            @RequestParam ModuleTradeTypeW type, @RequestParam String refId) {
        accountService.withdraw(accountId, amount, type, refId);
        return accountService.getBalance(accountId);
    }

    @PostMapping("/deposit")
    public BigDecimal deposit(@RequestParam Long accountId, @RequestParam BigDecimal amount,
            @RequestParam ModuleTradeTypeD type, @RequestParam String refId) {
        accountService.deposit(accountId, amount, type, refId);
        return accountService.getBalance(accountId);
    }

   
}