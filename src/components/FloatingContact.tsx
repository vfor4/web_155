import { Facebook, MessageCircle, Phone } from 'lucide-react'
import { Link } from 'react-router-dom'
import { useTranslation } from 'react-i18next'
import { contactConfig } from '../config/contact'

export function FloatingContact() {
  const { t } = useTranslation('common')

  return (
    <nav className="floating-contact" aria-label={t('floatingContact.navLabel')}>
      <Link className="floating-contact-link floating-contact-phone" to="/#quote" aria-label={t('floatingContact.phone')}>
        <Phone size={19} aria-hidden="true" />
        <span>{t('floatingContact.phone')}</span>
      </Link>
      <a className="floating-contact-link floating-contact-facebook" href={contactConfig.facebookUrl} target="_blank" rel="noopener noreferrer" aria-label={t('floatingContact.facebook')}>
        <Facebook size={19} aria-hidden="true" />
        <span>{t('floatingContact.facebook')}</span>
      </a>
      <a className="floating-contact-link floating-contact-zalo" href={contactConfig.zaloUrl} target="_blank" rel="noopener noreferrer" aria-label={t('floatingContact.zalo')}>
        <MessageCircle size={19} aria-hidden="true" />
        <span>{t('floatingContact.zalo')}</span>
      </a>
    </nav>
  )
}
