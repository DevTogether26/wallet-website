package com.io.github.dev26.wallet.transfer;

/**
 * 轉帳狀態。目前轉帳在同一個資料庫交易內完成：成功就 commit，失敗就整筆 rollback（不會留下紀錄），
 * 所以資料庫裡只會出現 SUCCESS。保留 enum 是為了之後擴充（例如 PENDING、REVERSED 沖正）。
 *
 * 注意：允許的值在 Java（這個 enum）和資料庫（V1 的 CHECK 約束 chk_transfer_status）各有一份，
 * 新增狀態時兩邊都要改；只改 Java，寫入時會被資料庫拒絕。
 */
public enum TransferStatus {
    SUCCESS
}
