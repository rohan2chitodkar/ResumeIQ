import { useEffect, useState } from 'react'
import { getHistory } from '../services/resumeService'
import AnalysisCard from '../components/AnalysisCard'
import styles from './HistoryPage.module.css'

export default function HistoryPage() {
  const [history, setHistory] = useState([])
  const [loading, setLoading] = useState(true)
  const [filter, setFilter] = useState('all')

  useEffect(() => {
    getHistory()
      .then(({ data }) => setHistory(data))
      .catch(() => {})
      .finally(() => setLoading(false))
  }, [])

  const filtered = history.filter(h => {
    if (filter === 'high')   return h.matchScore >= 75
    if (filter === 'medium') return h.matchScore >= 50 && h.matchScore < 75
    if (filter === 'low')    return h.matchScore < 50
    return true
  })

  return (
    <div className={styles.page}>
      <div className={styles.header}>
        <h1>Analysis History</h1>
        <p>{history.length} total {history.length === 1 ? 'analysis' : 'analyses'} by ResumeIQ</p>
      </div>

      <div className={styles.filters}>
        {[
          { key: 'all',    label: 'All Results' },
          { key: 'high',   label: '✅ 75+ Match' },
          { key: 'medium', label: '⚠️ 50–74' },
          { key: 'low',    label: '❌ Under 50' },
        ].map(f => (
          <button key={f.key}
            className={`${styles.filterBtn} ${filter === f.key ? styles.active : ''}`}
            onClick={() => setFilter(f.key)}>
            {f.label}
          </button>
        ))}
      </div>

      {loading ? (
        <div className={styles.empty}>Loading your history…</div>
      ) : filtered.length === 0 ? (
        <div className={styles.empty}>
          {history.length === 0
            ? 'No analyses yet. Go to Analyze to get started!'
            : 'No results match this filter.'}
        </div>
      ) : (
        <div className={styles.list}>
          {filtered.map(item => (
            <AnalysisCard key={item.analysisId} result={item} />
          ))}
        </div>
      )}
    </div>
  )
}
