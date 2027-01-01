package com.io.github.dev26.wallet.transfer;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;


// 不放userId，由 CurrentUser 做目前登入者驗證(安全性)
public record TransferRequest(
        @NotNull(message = "轉出帳戶不可為空") 
        Long fromAccountId,

        @NotNull(message = "轉入帳戶不可為空") 
        Long toAccountId,

        @NotNull(message = "金額不可為空")
        @DecimalMin(value = "0.01", message = "金額至少 0.01")   // 擋掉 0 與負數
        @Digits(integer = 13, fraction = 2, message = "金額最多 13 位整數、2 位小數")
        BigDecimal amount,

        @NotBlank(message = "idempotencyKey 不可空白")
        @Size(max = 64, message = "idempotencyKey 最長 64 字")
        String idempotencyKey
) {
}
