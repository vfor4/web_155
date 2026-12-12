import { Link } from 'react-router-dom'
import { useTranslation } from 'react-i18next'

export function SiteFooter() {
  const { t } = useTranslation('common')
  return <footer className="footer"><div className="site-container"><div className="footer-main"><div className="footer-brand"><Link to="/" className="brand brand-light"><span className="brand-mark"><i/><i/><i/></span><span><b>KDH</b><small>PACK</small></span></Link><p>{t('footer.company')}</p><span>{t('footer.description')}</span></div><div><h4>{t('footer.office')}</h4><p>{t('footer.officeAddress')}<br/>{t('footer.city')}</p></div><div><h4>{t('footer.warehouse')}</h4><p>{t('footer.warehouseAddress')}<br/>{t('footer.province')}</p></div><div><h4>{t('footer.contact')}</h4><p>{t('footer.hotline')}: {t('phone')}<br/>{t('email')}</p><div className="social-links"><Link to="/#quote">{t('footer.zalo')}</Link><a href="mailto:info@kdhpack.vn">{t('email')}</a></div></div></div><div className="copyright"><span>© 2026 {t('footer.company')} · {t('footer.tax')}</span><span>{t('footer.built')}</span></div></div></footer>
}
