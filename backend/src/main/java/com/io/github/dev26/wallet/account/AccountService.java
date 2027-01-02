package com.io.github.dev26.wallet.account;

import java.math.BigDecimal;
import java.util.List;

import com.io.github.dev26.wallet.account.model.AccountSummary;
import com.io.github.dev26.wallet.account.model.ModuleTradeTypeD;
import com.io.github.dev26.wallet.account.model.ModuleTradeTypeW;


/**
 * ★ 其他模組入口 ★
 *
 * 共同規則：
 *   1. amount 一律傳「正數」，最多 2 位小數；扣款或入帳由方法名稱決定
 *   2. refType 只能用 RefType 裡的常數；withdraw 只收 STOCK_BUY、MORTGAGE_PAYMENT；deposit 只收 STOCK_SELL、HOUSE_SALE
 *   3. refId = 你那邊這張單的編號（例如股票訂單號），不可空白。
 *      同一個帳戶 + refType + refId + 方向「只會生效一次」：重送同一張單不會重複扣款（冪等），
 *      但若 refId 相同、金額不同，會丟 IDEMPOTENCY_KEY_CONFLICT
 *   4. 失敗一律丟（RuntimeException）。若你的方法有 @Transactional，例外往外傳，
 *      你建立的單也會一起 rollback。請不要 catch 之後吞掉
 *   5. 不需要自己開交易：我的方法會「加入」你已經開的交易，兩邊一起成功或一起失敗
 *   6. 每次 withdraw / deposit 我會同時對 SYSTEM 帳戶記一筆相反的分錄（複式記帳），
 *      所以 SYSTEM 帳戶的那一列會被鎖到你的交易結束。請盡量「把 withdraw / deposit 放在交易的最後面」，
 *      並避免在同一個交易裡做耗時的事（例如呼叫外部服務），否則會拖慢所有人的動帳
 */

public interface AccountService {
    void withdraw(Long accountId, BigDecimal amount, ModuleTradeTypeW refType, String refId);
    void deposit(Long accountId, BigDecimal amount, ModuleTradeTypeD refType, String refId);

     /**
     * 查餘額，只能拿來「顯示」或「提示」，不能拿來當「錢夠不夠」的最終判斷：
     * 查餘額和扣款之間有空檔，兩個請求同時進來都會看到夠，結果都去扣。
     * 正確做法是直接呼叫 withdraw，由它在內部（鎖定之後）檢查餘額，不足時接住例外即可。
     */
    BigDecimal getBalance(Long accountId);

    /** 列出這位使用者的所有帳戶，讓他選「要從哪個帳戶付款」。同樣只用來顯示。 */
    List<AccountSummary> listAccounts();
}
