package com.io.github.dev26.wallet.auth.model;

import jakarta.validation.constraints.NotBlank;

public record LoginRequest(
    @NotBlank(message = "帳號不可空白") String username,
    @NotBlank(message = "密碼不可空白") String password
) {
}
