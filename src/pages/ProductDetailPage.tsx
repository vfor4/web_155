import { useEffect, useState } from 'react'
import { Link, useParams } from 'react-router-dom'
import { ArrowRight, Check, ChevronRight, ClipboardList, Layers3, Ruler, ShieldCheck } from 'lucide-react'
import { useTranslation } from 'react-i18next'
import { productGroups } from '../data/homepage'
import { generalProductCopy, productDetailCopy } from '../data/productDetails'
import { localized } from '../i18n/localized'
import { publicAsset } from '../config/publicAsset'

export function ProductDetailPage() {
  const { slug = '' } = useParams()
  const { t, i18n } = useTranslation('product')
  const { t: commonT } = useTranslation('common')
  const [activeImage, setActiveImage] = useState(0)
  const group = productGroups.find(category => category.items.some(item => item.slug === slug))
  const product = group?.items.find(item => item.slug === slug)
  const productName = product ? localized(product.name, i18n.language) : ''
  useEffect(() => { if (productName) document.title = `${productName} | KDH Pack` }, [productName])

  if (!product || !group) {
    return <main className="not-found site-container"><span className="eyebrow">{t('notFound.eyebrow')}</span><h1>{t('notFound.title')}</h1><p>{t('notFound.description')}</p><Link to="/#products" className="button button-blue">{t('notFound.button')} <ArrowRight size={15}/></Link></main>
  }

  const detail = productDetailCopy[slug] ?? generalProductCopy
  const relatedProducts = group.items.filter(item => item.slug !== product.slug).slice(0, 4)
  const gallery = [product.image, ...detail.gallery.filter(image => image !== product.image)].slice(0, 3)
  const categoryName = localized(group.name, i18n.language)
  const featureTitles = t('features.titles', { returnObjects: true }) as string[]

  return <main className="product-detail-page">
    <div className="site-container">
      <nav className="breadcrumbs" aria-label={commonT('breadcrumbLabel')}><Link to="/">{commonT('nav.home')}</Link><ChevronRight size={14}/><Link to="/#products">{t('breadcrumb.products')}</Link><ChevronRight size={14}/><Link to={`/#${group.id}`}>{categoryName}</Link><ChevronRight size={14}/><span aria-current="page">{productName}</span></nav>

      <section className="detail-overview">
        <div className="detail-gallery">
          <div className="detail-main-image"><img src={publicAsset(gallery[activeImage])} alt={t('imageAlt', { name: productName, number: activeImage + 1 })}/><span className="illustration-tag">{t('imageLabel')}</span></div>
          <div className="detail-thumbnails" aria-label={t('thumbnailList')}>{gallery.map((image, index) => <button key={image} className={activeImage === index ? 'active' : ''} aria-label={t('thumbnail', { number: index + 1 })} aria-pressed={activeImage === index} onClick={() => setActiveImage(index)}><img src={publicAsset(image)} alt=""/></button>)}</div>
          <p className="image-disclaimer">{t('imageDisclaimer')}</p>
        </div>
        <div className="detail-summary"><span className="eyebrow">{categoryName}</span><h1>{productName}</h1><p className="detail-lead">{localized(detail.overview, i18n.language)}</p><ul className="summary-benefits">{detail.highlights.map((item, index) => <li key={index}><Check size={16}/>{localized(item, i18n.language)}</li>)}</ul><div className="summary-meta"><div><span>{t('summary.category')}</span><b>{categoryName}</b></div>{detail.materials && <div><span>{t('summary.material')}</span><b>{localized(detail.materials[0], i18n.language)}</b></div>}<div><span>{t('summary.configuration')}</span><b>{t('summary.bySample')}</b></div></div><Link to="/#quote" className="button button-red detail-cta">{t('summary.quote')} <ArrowRight size={16}/></Link><p className="summary-contact">{t('summary.quickContact')} <a href="tel:02800000000">{t('summary.contactLink')}</a></p></div>
      </section>

      <section className="detail-description"><div className="detail-section-heading"><span className="eyebrow">{t('description.eyebrow')}</span><h2>{t('description.title')}</h2></div><div className="description-content"><p>{localized(detail.description, i18n.language)}</p><div className="customization-note"><ClipboardList size={23}/><div><h3>{t('description.configurationTitle')}</h3><p>{localized(detail.customization, i18n.language)}</p><span>{t('description.technicalNote')}</span></div></div></div></section>

      <section className="detail-features"><div className="detail-section-heading"><span className="eyebrow">{t('features.eyebrow')}</span><h2>{t('features.title')}</h2><p>{t('features.description')}</p></div><div className="detail-feature-grid">{detail.highlights.map((item, index) => { const Icon = [Layers3, ShieldCheck, Ruler][index % 3]; return <article className="detail-feature-card" key={index}><span className="feature-icon"><Icon size={22}/></span><span className="feature-num">0{index + 1}</span><h3>{featureTitles[index % featureTitles.length]}</h3><p>{localized(item, i18n.language)}</p></article> })}</div></section>

      <section className="detail-applications"><div className="detail-section-heading"><span className="eyebrow">{t('applications.eyebrow')}</span><h2>{t('applications.title')}</h2><p>{t('applications.description')}</p></div><div className="application-grid">{detail.applications.map((application, index) => <article className="application-card" key={index}><img src={publicAsset(application.image)} alt="" loading="lazy"/><div><h3>{localized(application.title, i18n.language)}</h3><p>{localized(application.note, i18n.language)}</p></div></article>)}</div></section>

      <section className="related-products"><div className="related-heading"><div><span className="eyebrow">{t('related.eyebrow')}</span><h2>{t('related.title')}</h2></div><Link to={`/#${group.id}`} className="text-link">{t('related.viewCategory')} <ArrowRight size={14}/></Link></div><div className="related-grid">{relatedProducts.map(item => { const name = localized(item.name, i18n.language); return <Link to={`/san-pham/${item.slug}`} className="product-card" key={item.slug}><div className="product-image"><img src={publicAsset(item.image)} alt={name} loading="lazy"/></div><div className="product-info"><h3>{name}</h3><span className="text-link">{t('summary.detail')} <ArrowRight size={12}/></span></div></Link> })}</div></section>
    </div>
    <section className="detail-bottom-cta"><div className="site-container detail-bottom-inner"><div><span className="eyebrow light">{t('cta.eyebrow')}</span><h2>{t('cta.title')}</h2><p>{t('cta.description')}</p></div><Link to="/#quote" className="button button-red">{t('cta.button')} <ArrowRight size={16}/></Link></div></section>
  </main>
}
