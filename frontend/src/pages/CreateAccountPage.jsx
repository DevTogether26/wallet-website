import { useState } from 'react'
import { Alert, Button, Form, Input } from 'antd'
import { createAccount } from '../api/mockApi'

function CreateAccountPage() {
  const [form] = Form.useForm()
  const [loading, setLoading] = useState(false)
  const [created, setCreated] = useState(null)

  function handleFinish(values) {
    setLoading(true)
    createAccount({
      name: values.name,
      initialBalance: values.initialBalance,
    })
      .then((account) => {
        setCreated(account)
        form.resetFields()
      })
      .finally(() => setLoading(false))
  }

  return (
    <div>
      <Form form={form} layout="vertical" onFinish={handleFinish}>
        <Form.Item
          label="戶名"
          name="name"
          rules={[
            { required: true, message: '請輸入戶名' },
            { max: 20, message: '戶名最多 20 個字' },
          ]}
        >
          <Input placeholder="例如 王小明" />
        </Form.Item>

        <Form.Item
          label="初始餘額"
          name="initialBalance"
          rules={[
            { required: true, message: '請輸入初始餘額' },
            {
              pattern: /^\d+(\.\d{1,2})?$/,
              message: '請輸入金額，最多兩位小數',
            },
          ]}
        >
          <Input prefix="NT$" placeholder="例如 1000 或 1000.50" />
        </Form.Item>

        <Button type="primary" htmlType="submit" loading={loading}>
          開戶
        </Button>
      </Form>

      {created && (
        <Alert
          style={{ marginTop: 16 }}
          type="success"
          message={`開戶成功！帳號 ${created.id}，戶名 ${created.name}，餘額 NT$ ${created.balance}`}
        />
      )}
    </div>
  )
}

export default CreateAccountPage