package com.io.github.dev26.wallet.account.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;


public record CreateAccountRequest(
        @NotBlank(message = "帳戶名稱不可空白") 
        @Size(max = 50, message = "帳戶名稱最長 50 字")
        String name
) {
}
