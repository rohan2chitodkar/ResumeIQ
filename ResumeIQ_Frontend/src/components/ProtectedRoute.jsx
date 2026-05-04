import { Navigate, Outlet } from 'react-router-dom'
import { useAuth } from '../context/AuthContext'

export default function ProtectedRoute() {
  const { user, loading } = useAuth()
  if (loading) return (
    <div style={{ minHeight:'100vh', display:'flex', alignItems:'center', justifyContent:'center' }}>
      <div style={{ textAlign:'center', color:'#64748b' }}>
        <div style={{ fontSize:'2rem', marginBottom:'8px' }}>🧠</div>
        <p>Loading ResumeIQ…</p>
      </div>
    </div>
  )
  return user ? <Outlet /> : <Navigate to="/login" replace />
}
