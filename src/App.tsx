import { useEffect, useState, type FormEvent } from 'react'
import { Link, Route, Routes, useLocation } from 'react-router-dom'
import { ArrowRight, Check, ChevronLeft, ChevronRight, Factory, Box, PackageCheck, Phone } from 'lucide-react'
import { useTranslation } from 'react-i18next'
import { localized } from './i18n/localized'
import { publicAsset } from './config/publicAsset'
import { productGroups } from './data/homepage'
import { featuredArticles } from './data/articles'
import { ProductDetailPage } from './pages/ProductDetailPage'
import { ArticleDetailPage } from './pages/ArticleDetailPage'
import { SiteHeader } from './components/SiteHeader'
import { SiteFooter } from './components/SiteFooter'
import { FloatingContact } from './components/FloatingContact'

const heroImages = [
  publicAsset('/images/hero-warehouse.svg'),
  publicAsset('/images/factory.svg'),
]

function Hero() {
  const [active, setActive] = useState(0)
  const { t } = useTranslation('home')
  const move = (direction: number) => setActive((active + direction + heroImages.length) % heroImages.length)
  return <section id="top" className="hero" style={{ backgroundImage: `linear-gradient(90deg, rgba(5,28,67,.72), rgba(6,35,82,.17)), url(${heroImages[active]})` }}>
    <div className="site-container hero-content"><span className="eyebrow light">{t('hero.eyebrow')}</span><h1>{t('hero.title')}</h1><p>{t('hero.description')}</p><a href="#quote" className="button button-red">{t('hero.cta')} <ArrowRight size={16}/></a></div>
    <button className="hero-arrow previous" aria-label={t('hero.previous')} onClick={() => move(-1)}><ChevronLeft/></button><button className="hero-arrow next" aria-label={t('hero.next')} onClick={() => move(1)}><ChevronRight/></button><div className="hero-dots">{heroImages.map((_, i) => <button aria-label={t('hero.image', { number: i + 1 })} className={i === active ? 'selected' : ''} onClick={() => setActive(i)} key={i}/>)}</div>
  </section>
}

function SectionTitle({ kicker, title }: { kicker?: string; title: string }) {
  return <div className="section-title">{kicker && <span className="eyebrow">{kicker}</span>}<h2>{title}</h2><span className="title-rule"/></div>
}

function About() {
  const { t } = useTranslation('home')
  return <section className="about-section site-container" id="about"><div className="about-copy"><span className="eyebrow">{t('about.eyebrow')}</span><h2>{t('about.title')}</h2><p>{t('about.description')}</p><ul>{(t('about.benefits', { returnObjects: true }) as string[]).map(item => <li key={item}><Check size={15}/>{item}</li>)}</ul><a className="button button-blue" href="#quote">{t('about.cta')} <ArrowRight size={15}/></a></div><div className="about-visual"><img src={publicAsset('/images/factory.svg')} alt={t('about.imageAlt')}/><div className="visual-caption"><Factory size={16}/> {t('about.imageCaption')}</div></div></section>
}

function Services() {
  const { t, i18n } = useTranslation('home')
  const serviceCopy = [t('services.tray'), t('services.cargo'), t('services.supplies')]
  const serviceIcons = [Box, PackageCheck, Factory]
  return <section className="services site-container"><SectionTitle kicker={t('services.eyebrow')} title={t('services.title')}/><div className="service-grid">{productGroups.map((group, i) => { const Icon = serviceIcons[i]; return <a href="#products" className="service-card" key={group.id}><span className="service-icon"><Icon size={21}/></span><h3>{localized(group.name, i18n.language)}</h3><p>{serviceCopy[i]}</p><span className="text-link">{t('services.view')} <ArrowRight size={13}/></span><span className="service-number">0{i + 1}</span></a> })}</div></section>
}

function ProductSections() {
  const { t, i18n } = useTranslation('home')
  return <section id="products" className="products-wrap"><div className="site-container"><div className="products-heading"><SectionTitle title={t('products.title')}/><div className="product-tabs">{productGroups.map(g => <a href={`#${g.id}`} key={g.id}>{localized(g.name, i18n.language)}</a>)}</div></div>
    {productGroups.map(group => <section className="product-group" id={group.id} key={group.id}><div className="group-header"><span className="group-number">{group.number}</span><div className="group-heading"><h3>{localized(group.name, i18n.language)}</h3><p>{localized(group.description, i18n.language)}</p></div><Link to={`/#${group.id}`} className="text-link see-all">{t('products.seeAll')} <ArrowRight size={14}/></Link></div><div className="product-grid">{group.items.map((item, i) => { const name = localized(item.name, i18n.language); return <Link to={`/san-pham/${item.slug}`} className="product-card" key={item.slug}><div className="product-image"><img src={publicAsset(item.image)} alt={name} loading="lazy"/><span>{t('products.imageNumber', { number: String(i + 1).padStart(2, '0') })}</span></div><div className="product-info"><h4>{name}</h4><span className="text-link">{t('products.detail')} <ArrowRight size={12}/></span></div></Link> })}</div></section>)}
  </div></section>
}

function Process() {
  const { t } = useTranslation('home')
  const steps = t('process.steps', { returnObjects: true }) as { title: string; body: string }[]
  return <section className="process-section" id="process"><div className="site-container"><SectionTitle kicker={t('process.eyebrow')} title={t('process.title')}/><div className="steps">{steps.map(({ title, body }, i) => <div className="step" key={title}><span className="step-num">0{i + 1}</span><h3>{title}</h3><p>{body}</p></div>)}</div></div></section>
}

function Articles() {
  const { t, i18n } = useTranslation('home')
  return <section id="articles" className="articles-section site-container"><SectionTitle kicker={t('articles.eyebrow')} title={t('articles.title')}/><div className="article-grid">{featuredArticles.map((article, i) => <Link className="article-card" to={`/kien-thuc/${article.slug}`} key={article.slug}><div className="article-image"><img src={publicAsset(article.image)} alt={localized(article.imageAlt, i18n.language)} loading="lazy"/><span>{localized(article.category, i18n.language)}</span></div><div className="article-copy"><span className="article-index">{t('articles.index', { number: `0${i + 1}` })}</span><h3>{localized(article.title, i18n.language)}</h3><p>{localized(article.excerpt, i18n.language)}</p><span className="text-link">{t('articles.read')} <ArrowRight size={13}/></span></div></Link>)}</div></section>
}

function QuoteForm() {
  const { t: homeT } = useTranslation('home')
  const { t: contactT } = useTranslation('contact')
  const { t: commonT } = useTranslation('common')
  const [sent, setSent] = useState(false)
  const [error, setError] = useState('')
  const submit = (event: FormEvent<HTMLFormElement>) => {
    event.preventDefault()
    const values = new FormData(event.currentTarget)
    const requiredFields = ['company', 'person', 'phone', 'product']
    if (requiredFields.some(field => !String(values.get(field) ?? '').trim())) {
      setError(contactT('form.errors.required'))
      setSent(false)
      return
    }
    if (!/^[0-9+() -]{8,}$/.test(String(values.get('phone')))) {
      setError(contactT('form.errors.phone'))
      setSent(false)
      return
    }
    setError('')
    setSent(true)
  }
  return <section id="quote" className="quote-section"><div className="site-container quote-layout"><div className="quote-intro"><span className="eyebrow">{homeT('quote.eyebrow')}</span><h2>{homeT('quote.title')}</h2><p>{homeT('quote.description')}</p><a href="tel:02800000000" className="quote-phone"><Phone size={17}/> {commonT('phone')}</a></div><form className="quote-form" noValidate onSubmit={submit} onChange={() => { setError(''); setSent(false) }}><label>{contactT('form.company')}<input name="company" placeholder={contactT('form.companyPlaceholder')} required/></label><label>{contactT('form.person')}<input name="person" placeholder={contactT('form.personPlaceholder')} required/></label><label>{contactT('form.phone')}<input name="phone" type="tel" placeholder={contactT('form.phonePlaceholder')} required/></label><label>{contactT('form.product')}<input name="product" placeholder={contactT('form.productPlaceholder')} required/></label><label className="message-label">{contactT('form.message')}<textarea name="message" rows={3} placeholder={contactT('form.messagePlaceholder')}/></label><button className="button button-red submit-button" type="submit">{sent ? contactT('form.successButton') : contactT('form.submit')} <ArrowRight size={16}/></button>{error && <p className="form-error" role="alert">{error}</p>}{sent && <p className="form-success" role="status">{contactT('form.success')}</p>}</form></div></section>
}

function HomePage() {
  const { t } = useTranslation('common')
  useEffect(() => { document.title = t('documentTitle') }, [t])
  return <main><Hero/><About/><Services/><ProductSections/><Process/><Articles/><QuoteForm/></main>
}

function NotFound() {
  const { t } = useTranslation('common')
  return <main className="not-found site-container"><span className="eyebrow">{t('notFound.eyebrow')}</span><h1>{t('notFound.title')}</h1><p>{t('notFound.description')}</p><Link to="/" className="button button-blue">{t('notFound.home')} <ArrowRight size={15}/></Link></main>
}

function RouteScrollManager() {
  const { pathname, hash } = useLocation()
  useEffect(() => {
    if (hash) {
      requestAnimationFrame(() => document.getElementById(decodeURIComponent(hash.slice(1)))?.scrollIntoView())
    } else {
      window.scrollTo(0, 0)
    }
  }, [pathname, hash])
  return null
}

export default function App() {
  return <><RouteScrollManager/><SiteHeader/><Routes><Route path="/" element={<HomePage/>}/><Route path="/san-pham/:slug" element={<ProductDetailPage/>}/><Route path="/kien-thuc/:slug" element={<ArticleDetailPage/>}/><Route path="*" element={<NotFound/>}/></Routes><SiteFooter/><FloatingContact/></>
}
