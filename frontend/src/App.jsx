import { Tabs, Typography } from 'antd'
import CreateAccountPage from './pages/CreateAccountPage'
import BalancePage from './pages/BalancePage'
import TransferPage from './pages/TransferPage'
import TransactionsPage from './pages/TransactionsPage'

const { Title } = Typography

const tabItems = [
  { key: 'balance', label: '總覽', children: <BalancePage /> },
  { key: 'create', label: '開戶', children: <CreateAccountPage /> },
  { key: 'transfer', label: '轉帳', children: <TransferPage /> },
  { key: 'transactions', label: '交易明細', children: <TransactionsPage /> },
]

function App() {
  return (
    <div style={{ maxWidth: 640, margin: '0 auto', padding: 24 }}>
      <Title level={2}>錢包</Title>
      <Tabs items={tabItems} />
    </div>
  )
}


export default App