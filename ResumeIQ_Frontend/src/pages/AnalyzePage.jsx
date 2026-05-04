import { useState, useCallback } from 'react'
import { useDropzone } from 'react-dropzone'
import { analyzeResume } from '../services/resumeService'
import AnalysisCard from '../components/AnalysisCard'
import styles from './AnalyzePage.module.css'

export default function AnalyzePage() {
  const [file, setFile] = useState(null)
  const [jobDesc, setJobDesc] = useState('')
  const [result, setResult] = useState(null)
  const [loading, setLoading] = useState(false)
  const [error, setError] = useState('')

  const onDrop = useCallback((accepted) => {
    if (accepted[0]) setFile(accepted[0])
  }, [])

  const { getRootProps, getInputProps, isDragActive } = useDropzone({
    onDrop,
    accept: {
      'application/pdf': ['.pdf'],
      'application/vnd.openxmlformats-officedocument.wordprocessingml.document': ['.docx'],
      'text/plain': ['.txt']
    },
    maxFiles: 1,
  })

  const handleAnalyze = async () => {
    if (!file || !jobDesc.trim()) return
    setError('')
    setLoading(true)
    setResult(null)
    try {
      const { data } = await analyzeResume(file, jobDesc)
      setResult(data)
      window.scrollTo({ top: 0, behavior: 'smooth' })
    } catch (err) {
      setError(err.response?.data?.message || 'Analysis failed. Please try again.')
    } finally {
      setLoading(false)
    }
  }

  const reset = () => { setFile(null); setResult(null); setJobDesc(''); setError('') }

  return (
    <div className={styles.page}>
      <div className={styles.header}>
        <h1>🧠 ResumeIQ Analyzer</h1>
        <p>Upload your resume and paste a job description to get your AI-powered IQ score.</p>
      </div>

      {result ? (
        <div className={styles.resultWrap}>
          <div className={styles.resultHeader}>
            <h2>✅ Analysis Complete</h2>
            <button onClick={reset} className={styles.resetBtn}>Analyze Another Resume</button>
          </div>
          <AnalysisCard result={result} />
        </div>
      ) : (
        <div className={styles.form}>
          {error && <div className={styles.error}>⚠️ {error}</div>}

          <div className={styles.section}>
            <label className={styles.label}>📄 Resume File</label>
            <div {...getRootProps()} className={`${styles.dropzone} ${isDragActive ? styles.dragActive : ''} ${file ? styles.hasFile : ''}`}>
              <input {...getInputProps()} />
              {file ? (
                <div className={styles.filePreview}>
                  <span className={styles.fileIcon}>📄</span>
                  <div>
                    <div className={styles.fileName}>{file.name}</div>
                    <div className={styles.fileSize}>{(file.size / 1024).toFixed(1)} KB — Ready to analyze</div>
                  </div>
                  <button className={styles.removeFile} onClick={e => { e.stopPropagation(); setFile(null) }}>✕</button>
                </div>
              ) : (
                <div className={styles.dropPrompt}>
                  <span>📁</span>
                  <p>{isDragActive ? 'Drop it here!' : 'Drag & drop your resume, or click to browse'}</p>
                  <span className={styles.hint}>Supports PDF, DOCX, TXT — max 10 MB</span>
                </div>
              )}
            </div>
          </div>

          <div className={styles.section}>
            <label className={styles.label}>💼 Job Description</label>
            <textarea
              className={styles.textarea}
              placeholder="Paste the full job description here…&#10;&#10;Include requirements, responsibilities, and required skills for best results."
              value={jobDesc}
              onChange={e => setJobDesc(e.target.value)}
              rows={10}
            />
            <span className={styles.charCount}>{jobDesc.length} characters</span>
          </div>

          <button
            className={styles.analyzeBtn}
            onClick={handleAnalyze}
            disabled={!file || !jobDesc.trim() || loading}
          >
            {loading ? (
              <><span className={styles.spinner} /> Analyzing with ResumeIQ…</>
            ) : '🧠 Analyze Resume'}
          </button>
        </div>
      )}
    </div>
  )
}
