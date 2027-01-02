# wallet-website
以 Spring Boot 開發的網頁錢包後端。

## 技術
- Java 21、Spring Boot 4.1.2
- Spring Security、Spring Data JPA
- MySQL 8、Flyway

## 如何執行
需求：Java 〈版本〉、Maven、MySQL 8.0.16 以上。

1. 建立資料庫，並在 `application.properties` 設定連線資訊。
2. 執行 `mvn spring-boot:run`，Flyway 會自動建立資料表。
3. API 位於 `http://localhost:8080`。

## 架構設計
### Security
Spring Security + Session
- WHY: 只有網頁，前後端同一個網站。

### DB
username存小寫，
- note: 不論使用者註冊時寫的是大寫還是小寫，後端統一轉成小寫。
    註冊 Abc / 檢查到 DB 已有 abc --> 註冊失敗
- WHY: Java 的 equals() 會分大小寫，MySQL 預設不分，所以先統一成小寫，兩邊的判斷才一致。

同時註冊：兩個請求可能同時通過「帳號是否存在」的檢查，所以資料庫另外加上 UNIQUE 約束，只有一筆會成功，另一筆回傳 409。


### API

| Method | Path | 說明 | 成功 |
| --- | --- | --- | --- | 
| POST | `/api/auth/register` | 註冊，不會自動登入 | 201 | 
| POST | `/api/auth/login` | 登入 | 200 | 
| GET | `/api/auth/me` | 查詢目前登入者 | 200 | 
| POST | `/api/auth/logout` | 登出 | 204 | 
| POST | `/api/accounts` | 開戶 | 201 | 
| GET | `/api/accuonts` | 查詢目前登入者所有帳戶 | 200 | 
| PATCH | `/api/accounts/{accountId}` | 改名 | 200 |
| POST | `/api/transfer` | 轉帳 | 201 |

### JSESSIONID
| action | JSESSIONID | 補充說明 |
| --- | --- | --- |
| register | not renew | 註冊後不自動登入，仍需使用者自行去登入 |
| login | renew |
| get current user | not renew |
| logout | not renew / Invalid | 瀏覽器的 Cookie 不變 |

## 功能進度

✅ 註冊、登入、登出、查詢目前登入者　　

✅ 開帳戶、查詢帳戶列表　　

✅ 修改帳戶名稱　　

✅ 轉帳初步功能　　

✅ 組員模組的交易扣款　　

✅ 交易明細　　

- [ ] 對帳　　
