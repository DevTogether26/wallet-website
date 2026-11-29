let nextAccountId = 3
let nextTransactionId = 1

// 預設兩個測試帳戶，方便直接測轉帳（不需要可以刪掉）
const accounts = [
  { id: 1, name: '王小明', balance: '1000.00', createdAt: new Date().toISOString() },
  { id: 2, name: '李小華', balance: '500.00', createdAt: new Date().toISOString() },
]
const transactions = []

function delay(ms) {
  return new Promise((resolve) => setTimeout(resolve, ms))
}

// 金額字串 "1234.5" -> 123450n（以「分」為單位的整數），避免浮點數誤差
function toCents(amount) {
  const [intPart, decPart = ''] = amount.split('.')
  return BigInt(intPart) * 100n + BigInt(decPart.padEnd(2, '0'))
}

// 123450n -> "1234.50"
function fromCents(cents) {
  const intPart = cents / 100n
  const decPart = (cents % 100n).toString().padStart(2, '0')
  return `${intPart}.${decPart}`
}

function findAccount(id) {
  const account = accounts.find((a) => a.id === Number(id))
  if (!account) {
    throw new Error(`找不到帳號 ${id}`)
  }
  return account
}

// POST /api/accounts
export function createAccount({ name, initialBalance }) {
  return delay(300).then(() => {
    const account = {
      id: nextAccountId,
      name: name,
      balance: fromCents(toCents(initialBalance)),
      createdAt: new Date().toISOString(),
    }
    nextAccountId = nextAccountId + 1
    accounts.push(account)
    return account
  })
}

// GET /api/accounts/{id}/balance
export function getBalance(id) {
  return delay(300).then(() => {
    const account = findAccount(id)
    return { id: account.id, name: account.name, balance: account.balance }
  })
}

// POST /api/transfers
export function transfer({ fromAccountId, toAccountId, amount }) {
  return delay(300).then(() => {
    const source = findAccount(fromAccountId)
    const target = findAccount(toAccountId)
    if (source.id === target.id) {
      throw new Error('不能轉帳給自己')
    }
    const cents = toCents(amount)
    if (cents <= 0n) {
      throw new Error('轉帳金額必須大於 0')
    }
    const sourceBalance = toCents(source.balance)
    if (sourceBalance < cents) {
      throw new Error('餘額不足')
    }
    source.balance = fromCents(sourceBalance - cents)
    target.balance = fromCents(toCents(target.balance) + cents)

    const record = {
      id: nextTransactionId,
      fromAccountId: source.id,
      toAccountId: target.id,
      amount: fromCents(cents),
      createdAt: new Date().toISOString(),
    }
    nextTransactionId = nextTransactionId + 1
    transactions.push(record)
    return record
  })
}

// GET /api/accounts/{id}/transactions
export function getTransactions(accountId) {
  return delay(300).then(() => {
    const account = findAccount(accountId)
    return transactions
      .filter((t) => t.fromAccountId === account.id || t.toAccountId === account.id)
      .map((t) =>
        t.fromAccountId === account.id
          ? {
              id: t.id,
              type: 'OUT',
              counterpartyAccountId: t.toAccountId,
              amount: t.amount,
              createdAt: t.createdAt,
            }
          : {
              id: t.id,
              type: 'IN',
              counterpartyAccountId: t.fromAccountId,
              amount: t.amount,
              createdAt: t.createdAt,
            },
      )
      .reverse()
  })
}