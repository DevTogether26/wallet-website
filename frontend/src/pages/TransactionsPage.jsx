import { useState } from 'react'
import { Alert, Button, Form, Input, Table, Tag } from 'antd'
import { getTransactions } from '../api/mockApi'

const columns = [
  {
    title: '時間',
    dataIndex: 'createdAt',
    render: (value) => new Date(value).toLocaleString('zh-TW'),
  },
  {
    title: '類型',
    dataIndex: 'type',
    render: (value) =>
      value === 'OUT' ? <Tag color="red">轉出</Tag> : <Tag color="green">轉入</Tag>,
  },
  {
    title: '對方帳號',
    dataIndex: 'counterpartyAccountId',
  },
  {
    title: '金額 (NT$)',
    dataIndex: 'amount',
    align: 'right',
    render: (value, row) => (row.type === 'OUT' ? `-${value}` : `+${value}`),
  },
]

function TransactionsPage() {
  const [loading, setLoading] = useState(false)
  const [rows, setRows] = useState(null)
  const [error, setError] = useState(null)

  function handleFinish(values) {
    setLoading(true)
    setError(null)
    setRows(null)
    getTransactions(values.accountId)
      .then((data) => setRows(data))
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
          查詢交易明細
        </Button>
      </Form>

      {rows && (
        <Table
          style={{ marginTop: 16 }}
          columns={columns}
          dataSource={rows}
          rowKey="id"
          locale={{ emptyText: '沒有交易紀錄' }}
        />
      )}

      {error && <Alert style={{ marginTop: 16 }} type="error" message={error} />}
    </div>
  )
}

export default TransactionsPage