package com.io.github.dev26.wallet.account;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.io.github.dev26.wallet.account.model.AccountRequest;
import com.io.github.dev26.wallet.account.model.AccountResponse;
import com.io.github.dev26.wallet.account.model.CreateAccountRequest;
import com.io.github.dev26.wallet.auth.security.CurrentUser;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    private final AccountManagementService accountManagementService;

    public AccountController(AccountManagementService accountService) {
        this.accountManagementService = accountService;
    }

    /** GET /api/accounts：列出我的所有帳戶。 */
    @GetMapping
    public List<AccountResponse> list() {
        return accountManagementService.list(CurrentUser.id());
    }

    /** POST /api/accounts：開戶 */
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED) 
    public AccountResponse open(@Valid @RequestBody CreateAccountRequest request) {
        return accountManagementService.open(CurrentUser.id(), request.name());
    }

    /** PATCH /api/accounts/{accountId}：修改帳戶名稱。 */
    @PatchMapping("/{accountId}")
    public AccountResponse rename(
            @PathVariable Long accountId,
            @Valid @RequestBody AccountRequest.RenameAccount request) {
        return accountManagementService.rename(CurrentUser.id(), accountId, request.newName());   
   }
}
