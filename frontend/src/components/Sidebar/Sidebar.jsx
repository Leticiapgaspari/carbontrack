import { NavLink, useNavigate } from 'react-router-dom'
import {
  HiOutlineChartBar,
  HiOutlinePlusCircle,
  HiOutlineDocumentChartBar,
  HiOutlineUser,
} from 'react-icons/hi2'
import { TbSatellite } from 'react-icons/tb'
import { RiLogoutBoxLine } from 'react-icons/ri'
import { useAuth } from '../../context/useAuth'
import CarbonTrackLogo from '../Logo/CarbonTrackLogo'
import styles from './Sidebar.module.css'

const NAV_ITEMS = [
  { to: '/dashboard', label: 'Dashboard', icon: HiOutlineChartBar },
  { to: '/new-area', label: 'Nova Área', icon: HiOutlinePlusCircle },
  { to: '/orbital-analysis', label: 'Análise Orbital', icon: TbSatellite },
  { to: '/reports', label: 'Relatórios', icon: HiOutlineDocumentChartBar },
  { to: '/profile', label: 'Perfil', icon: HiOutlineUser },
]

export default function Sidebar({ isOpen, onClose }) {
  const { currentOrg, logout } = useAuth()
  const navigate = useNavigate()

  const handleLogout = () => {
    logout()
    navigate('/login')
  }

  return (
    <aside className={`${styles.sidebar} ${isOpen ? styles.open : ''}`}>
      <div className={styles.logoArea}>
        <CarbonTrackLogo size="sm" />
      </div>

      <nav className={styles.nav}>
        {NAV_ITEMS.map(({ to, label, icon: Icon }) => (
          <NavLink
            key={to}
            to={to}
            className={({ isActive }) =>
              `${styles.navItem} ${isActive ? styles.active : ''}`
            }
            onClick={onClose}
          >
            <Icon className={styles.navIcon} />
            {label}
          </NavLink>
        ))}
      </nav>

      <div className={styles.footer}>
        {currentOrg && (
          <div className={styles.userRow}>
            <div className={styles.avatar}>
              {currentOrg.nome?.substring(0, 2).toUpperCase()}
            </div>
            <span className={styles.userName}>{currentOrg.nome}</span>
          </div>
        )}
        <button className={styles.logoutBtn} onClick={handleLogout}>
          <RiLogoutBoxLine />
          Sair da Plataforma
        </button>
      </div>
    </aside>
  )
}
