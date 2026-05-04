import ScoreGauge from './ScoreGauge'
import styles from './AnalysisCard.module.css'

export default function AnalysisCard({ result }) {
  return (
    <div className={styles.card}>
      <div className={styles.header}>
        <div className={styles.fileInfo}>
          <div className={styles.filename}>📄 {result.filename}</div>
          {result.createdAt && (
            <div className={styles.date}>
              {new Date(result.createdAt).toLocaleDateString('en-IN', {
                day: 'numeric', month: 'long', year: 'numeric'
              })}
            </div>
          )}
        </div>
        <ScoreGauge score={result.matchScore} />
      </div>

      <div className={styles.feedback}>
        <h4>🧠 ResumeIQ Feedback</h4>
        <p>{result.feedback}</p>
      </div>

      <div className={styles.grid}>
        <div className={styles.section}>
          <h4>⚠️ Skill Gaps</h4>
          <ul>
            {result.skillGaps?.map((gap, i) => (
              <li key={i} className={styles.gap}>{gap}</li>
            ))}
          </ul>
        </div>
        <div className={styles.section}>
          <h4>💡 Suggestions</h4>
          <ul>
            {result.suggestions?.map((s, i) => (
              <li key={i} className={styles.suggestion}>{s}</li>
            ))}
          </ul>
        </div>
      </div>
    </div>
  )
}
