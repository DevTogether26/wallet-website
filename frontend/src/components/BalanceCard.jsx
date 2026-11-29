// Statistic（顯示「標題 + 大數字」的元件）
import { Card, Statistic } from 'antd'

function BalanceCard({ accountId, name, balance }) {
  return (
    <Card title={`帳號 ${accountId} ${name}`}>
      <Statistic title="目前餘額 (NT$)" value={balance} />
    </Card>
  )
}

export default BalanceCard