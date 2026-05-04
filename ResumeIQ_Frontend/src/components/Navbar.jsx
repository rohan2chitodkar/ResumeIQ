import { NavLink, Outlet, useNavigate } from 'react-router-dom'
import { useAuth } from '../context/AuthContext'
import styles from './Navbar.module.css'

export default function Navbar() {
  const { user, logout } = useAuth()
  const navigate = useNavigate()

  const handleLogout = () => {
    logout()
    navigate('/login')
  }

  return (
    <div className={styles.layout}>
      <nav className={styles.nav}>
        <div className={styles.brand}>
          <span className={styles.logo}>🧠</span>
          <span>ResumeIQ</span>
        </div>
        <div className={styles.links}>
          <NavLink to="/" end className={({ isActive }) => isActive ? styles.active : ''}>Dashboard</NavLink>
          <NavLink to="/analyze" className={({ isActive }) => isActive ? styles.active : ''}>Analyze</NavLink>
          <NavLink to="/history" className={({ isActive }) => isActive ? styles.active : ''}>History</NavLink>
        </div>
        <div className={styles.user}>
          <span className={styles.avatar}>{user?.fullName?.[0]?.toUpperCase()}</span>
          <span className={styles.userName}>{user?.fullName}</span>
          <button onClick={handleLogout} className={styles.logout}>Logout</button>
        </div>
      </nav>
      <main className={styles.main}>
        <Outlet />
      </main>
    </div>
  )
}
