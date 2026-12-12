import { useState } from 'react'
import { Link } from 'react-router-dom'
import { ChevronDown, Mail, Menu, Phone, Search, X } from 'lucide-react'
import { useTranslation } from 'react-i18next'
import i18n from '../i18n'

export function SiteHeader() {
  const [open, setOpen] = useState(false)
  const { t } = useTranslation('common')
  const currentLanguage = i18n.resolvedLanguage?.startsWith('en') ? 'en' : 'vi'
  return <>
    <div className="topbar"><div className="site-container topbar-inner"><span>{t('tagline')}</span><div><a href="tel:02800000000"><Phone size={12}/> {t('phone')}</a><a href="mailto:info@kdhpack.vn"><Mail size={12}/> {t('email')}</a><div className="language-switch" aria-label={t('language.label')}>{(['vi', 'en'] as const).map(language => <button type="button" key={language} className={currentLanguage === language ? 'language-button active' : 'language-button'} aria-pressed={currentLanguage === language} aria-label={t('language.switchTo', { language: t(`language.${language}`) })} onClick={() => void i18n.changeLanguage(language)}>{t(`language.${language}`)}</button>)}</div></div></div></div>
    <header className="site-header"><div className="site-container header-inner">
      <Link to="/" className="brand" aria-label={t('brandHome')}><span className="brand-mark"><i/><i/><i/></span><span><b>KDH</b><small>PACK</small></span></Link>
      <button className="mobile-menu grid" onClick={() => setOpen(!open)} aria-label={open ? t('nav.closeMenu') : t('nav.openMenu')}>{open ? <X/> : <Menu/>}</button>
      <nav className={open ? 'main-nav is-open' : 'main-nav'}>
        <Link to="/#products" onClick={() => setOpen(false)}>{t('nav.products')} <ChevronDown size={12}/></Link><Link to="/#about" onClick={() => setOpen(false)}>{t('nav.about')} <ChevronDown size={12}/></Link><Link to="/#process" onClick={() => setOpen(false)}>{t('nav.solutions')} <ChevronDown size={12}/></Link><Link to="/#articles" onClick={() => setOpen(false)}>{t('nav.knowledge')} <ChevronDown size={12}/></Link><Link to="/#quote" onClick={() => setOpen(false)}>{t('nav.contact')}</Link>
        <button className="search-button" aria-label={t('nav.search')}><Search size={15}/></button>
      </nav>
    </div></header>
  </>
}
