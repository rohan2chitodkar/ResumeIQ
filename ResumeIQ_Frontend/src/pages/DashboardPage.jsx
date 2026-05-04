import { useEffect, useState } from 'react'
import { Link } from 'react-router-dom'
import { useAuth } from '../context/AuthContext'
import { getHistory } from '../services/resumeService'
import styles from './DashboardPage.module.css'

export default function DashboardPage() {
  const { user } = useAuth()
  const [history, setHistory] = useState([])
  const [loading, setLoading] = useState(true)

  useEffect(() => {
    getHistory()
      .then(({ data }) => setHistory(data))
      .catch(() => {})
      .finally(() => setLoading(false))
  }, [])

  const avg  = history.length ? Math.round(history.reduce((s, h) => s + h.matchScore, 0) / history.length) : 0
  const best = history.length ? Math.max(...history.map(h => h.matchScore)) : 0

  return (
    <div className={styles.page}>
      <div className={styles.welcome}>
        <div className={styles.welcomeText}>
          <h1>Welcome back, {user?.fullName?.split(' ')[0]} 👋</h1>
          <p>Upload a resume to get an instant AI-powered analysis by ResumeIQ.</p>
          <Link to="/analyze" className={styles.ctaBtn}>+ Analyze with ResumeIQ</Link>
        </div>
        <div className={styles.welcomeIcon}>🧠</div>
      </div>

      <div className={styles.stats}>
        <div className={styles.stat}>
          <span className={styles.statVal}>{history.length}</span>
          <span className={styles.statLabel}>Analyses Run</span>
        </div>
        <div className={styles.stat}>
          <span className={styles.statVal} style={{ color: '#4f46e5' }}>{avg}</span>
          <span className={styles.statLabel}>Avg. Match Score</span>
        </div>
        <div className={styles.stat}>
          <span className={styles.statVal} style={{ color: '#22c55e' }}>{best}</span>
          <span className={styles.statLabel}>Best Score</span>
        </div>
      </div>

      <div className={styles.recent}>
        <div className={styles.sectionHeader}>
          <h2>Recent Analyses</h2>
          {history.length > 0 && <Link to="/history">View all →</Link>}
        </div>

        {loading ? (
          <p className={styles.empty}>Loading…</p>
        ) : history.length === 0 ? (
          <div className={styles.emptyState}>
            <span>📋</span>
            <p>No analyses yet. Upload your first resume to get started.</p>
            <Link to="/analyze" className={styles.ctaBtn} style={{ background:'#4f46e5', color:'#fff' }}>
              Analyze Now
            </Link>
          </div>
        ) : (
          <div className={styles.list}>
            {history.slice(0, 5).map(item => (
              <div key={item.analysisId} className={styles.row}>
                <div className={styles.rowLeft}>
                  <span className={styles.fileIcon}>📄</span>
                  <div>
                    <div className={styles.rowName}>{item.filename}</div>
                    <div className={styles.rowDate}>
                      {new Date(item.createdAt).toLocaleDateString('en-IN', {
                        day: 'numeric', month: 'short', year: 'numeric'
                      })}
                    </div>
                  </div>
                </div>
                <div className={styles.scoreBadge} style={{
                  background: item.matchScore >= 75 ? '#f0fdf4' : item.matchScore >= 50 ? '#fffbeb' : '#fef2f2',
                  color: item.matchScore >= 75 ? '#15803d' : item.matchScore >= 50 ? '#b45309' : '#b91c1c'
                }}>
                  {item.matchScore}%
                </div>
              </div>
            ))}
          </div>
        )}
      </div>
    </div>
  )
}
