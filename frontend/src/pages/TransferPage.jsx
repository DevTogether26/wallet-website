import { useState } from 'react'
import { Alert, Button, Form, Input } from 'antd'
import { transfer } from '../api/mockApi'

const accountIdRules = [
  { required: true, message: '請輸入帳號' },
  { pattern: /^\d+$/, message: '帳號只能是數字' },
]

function TransferPage() {
  const [form] = Form.useForm()
  const [loading, setLoading] = useState(false)
  const [feedback, setFeedback] = useState(null)

  function handleFinish(values) {
    setLoading(true)
    setFeedback(null)
    transfer({
      fromAccountId: values.fromAccountId,
      toAccountId: values.toAccountId,
      amount: values.amount,
    })
      .then((record) => {
        setFeedback({
          type: 'success',
          text: `轉帳成功！帳號 ${record.fromAccountId} → 帳號 ${record.toAccountId}，金額 NT$ ${record.amount}（交易編號 ${record.id}）`,
        })
        form.resetFields()
      })
      .catch((err) => {
        setFeedback({ type: 'error', text: err.message })
      })
      .finally(() => setLoading(false))
  }

  return (
    <div>
      <Form form={form} layout="vertical" onFinish={handleFinish}>
        <Form.Item label="轉出帳號" name="fromAccountId" rules={accountIdRules}>
          <Input placeholder="例如 1" />
        </Form.Item>

        <Form.Item label="轉入帳號" name="toAccountId" rules={accountIdRules}>
          <Input placeholder="例如 2" />
        </Form.Item>

        <Form.Item
          label="轉帳金額"
          name="amount"
          rules={[
            { required: true, message: '請輸入金額' },
            {
              pattern: /^(?!0+(\.0{1,2})?$)\d+(\.\d{1,2})?$/,
              message: '請輸入大於 0 的金額，最多兩位小數',
            },
          ]}
        >
          <Input prefix="NT$" placeholder="例如 500 或 1234.50" />
        </Form.Item>

        <Button type="primary" htmlType="submit" loading={loading}>
          確認轉帳
        </Button>
      </Form>

      {feedback && (
        <Alert
          style={{ marginTop: 16 }}
          type={feedback.type}
          message={feedback.text}
        />
      )}
    </div>
  )
}

export default TransferPage