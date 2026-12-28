package com.io.github.dev26.wallet.auth.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record RegisterRequest(
    @NotBlank(message = "帳號不可空白")
    @Pattern(regexp = "^[A-Za-z0-9_]{3,30}$", message = "帳號為 3~30 個英數字或底線")
    String username,

    @NotBlank(message = "密碼不可空白")
    // 密碼不限制字元，使用者可以放符號，所以只需檢查長度。
    @Size(min = 8, max = 72, message = "密碼長度需為 8~72 字")
    @Pattern(regexp = "^[!-~]*$", message = "密碼只能使用半形英文、數字與符號，不可有空格")
    String password

) {    
}

/**
WHY: 8 和 72
下限 8：密碼太短容易被暴力破解。
上限 72：BCrypt 最多只處理 72 bytes。@Size 算的是字數，所以英數字剛好對得上，中文一字佔多個 byte，就可能超過。
 */