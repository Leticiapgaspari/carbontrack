// O SVG entra inline (não como <img>) para o currentColor herdar a cor do texto.
// O arquivo é um asset local e estático, por isso o dangerouslySetInnerHTML é seguro aqui.
import iconSvg from '../../assets/icon-carbontracker.svg?raw'
import styles from './CarbonTrackLogo.module.css'

/**
 * Logo do CarbonTrack Space: ícone + texto.
 * size: 'sm' (ícone 28px / texto 18px), 'md' (36px / 22px) ou 'lg' (56px / 32px).
 * A cor vem do elemento pai (currentColor); use `color` só para forçar outra.
 */
export default function CarbonTrackLogo({
  size = 'md',
  color,
  showText = true,
  className = '',
}) {
  return (
    <span
      className={`${styles.logo} ${styles[size]} ${className}`}
      style={color ? { color } : undefined}
      role={showText ? undefined : 'img'}
      aria-label={showText ? undefined : 'CarbonTrack Space'}
    >
      <span
        className={styles.icon}
        aria-hidden="true"
        dangerouslySetInnerHTML={{ __html: iconSvg }}
      />
      {showText && (
        <span className={styles.text}>
          <strong>CarbonTrack</strong> Space
        </span>
      )}
    </span>
  )
}
