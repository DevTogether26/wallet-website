import { useState } from 'react'
import { Alert, Button, Form, Input } from 'antd'
import BalanceCard from '../components/BalanceCard'
import { getBalance } from '../api/mockApi'

function BalancePage() {
  const [loading, setLoading] = useState(false)
  const [account, setAccount] = useState(null)
  const [error, setError] = useState(null)

  function handleFinish(values) {
    setLoading(true)
    setError(null)
    setAccount(null)
    getBalance(values.accountId)
      .then((data) => setAccount(data))
      .catch((err) => setError(err.message))
      .finally(() => setLoading(false))
  }

  return (
    <div>
      <Form layout="vertical" onFinish={handleFinish}>
        <Form.Item
          label="帳號"
          name="accountId"
          rules={[
            { required: true, message: '請輸入帳號' },
            { pattern: /^\d+$/, message: '帳號只能是數字' },
          ]}
        >
          <Input placeholder="例如 1" />
        </Form.Item>

        <Button type="primary" htmlType="submit" loading={loading}>
          查詢餘額
        </Button>
      </Form>

      {account && (
        <div style={{ marginTop: 16 }}>
          <BalanceCard
            accountId={account.id}
            name={account.name}
            balance={account.balance}
          />
        </div>
      )}

      {error && <Alert style={{ marginTop: 16 }} type="error" message={error} />}
    </div>
  )
}

export default BalancePage