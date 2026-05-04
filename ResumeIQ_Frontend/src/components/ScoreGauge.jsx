import { RadialBarChart, RadialBar, PolarAngleAxis } from 'recharts'

export default function ScoreGauge({ score }) {
  const color = score >= 75 ? '#22c55e' : score >= 50 ? '#f59e0b' : '#ef4444'
  const label = score >= 75 ? 'Excellent' : score >= 50 ? 'Good' : 'Needs Work'
  const data = [{ value: score, fill: color }]

  return (
    <div style={{ display: 'flex', flexDirection: 'column', alignItems: 'center' }}>
      <RadialBarChart width={160} height={160} innerRadius={55} outerRadius={75}
        data={data} startAngle={90} endAngle={-270}>
        <PolarAngleAxis type="number" domain={[0, 100]} angleAxisId={0} tick={false} />
        <RadialBar background={{ fill: '#f1f5f9' }} dataKey="value" angleAxisId={0} cornerRadius={8} />
      </RadialBarChart>
      <div style={{ marginTop: '-52px', textAlign: 'center' }}>
        <div style={{ fontSize: '1.8rem', fontWeight: 800, color, lineHeight: 1 }}>{score}</div>
        <div style={{ fontSize: '0.7rem', color: '#94a3b8', marginTop: 2 }}>{label}</div>
      </div>
    </div>
  )
}
