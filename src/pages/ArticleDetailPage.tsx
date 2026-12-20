import { useEffect, useState } from 'react'
import { Link, useParams } from 'react-router-dom'
import { ArrowRight, CalendarDays, Check, ChevronRight, Clock3, Copy, List, Share2 } from 'lucide-react'
import { useTranslation } from 'react-i18next'
import { articleCatalog } from '../data/articles'
import { localized } from '../i18n/localized'
import { publicAsset } from '../config/publicAsset'

export function ArticleDetailPage() {
  const { slug = '' } = useParams()
  const { t, i18n } = useTranslation('blog')
  const { t: commonT } = useTranslation('common')
  const article = articleCatalog.find(item => item.slug === slug)
  const relatedArticles = articleCatalog.filter(item => item.slug !== slug).slice(0, 3)
  const [activeSection, setActiveSection] = useState(article?.sections[0]?.id ?? '')
  const [copyStatus, setCopyStatus] = useState<'copied' | 'failed' | ''>('')
  const title = article ? localized(article.title, i18n.language) : ''

  useEffect(() => {
    if (!article) return
    setActiveSection(article.sections[0]?.id ?? '')
    const observer = new IntersectionObserver(entries => {
      const visible = entries.filter(entry => entry.isIntersecting).sort((a, b) => a.boundingClientRect.top - b.boundingClientRect.top)
      if (visible[0]) setActiveSection(visible[0].target.id)
    }, { rootMargin: '-110px 0px -65% 0px', threshold: 0 })
    article.sections.forEach(section => {
      const element = document.getElementById(section.id)
      if (element) observer.observe(element)
    })
    return () => observer.disconnect()
  }, [article])
  useEffect(() => { if (title) document.title = `${title} | KDH Pack` }, [title])

  if (!article) {
    return <main className="not-found site-container"><span className="eyebrow">{t('notFound.eyebrow')}</span><h1>{t('notFound.title')}</h1><p>{t('notFound.description')}</p><Link to="/#articles" className="button button-blue">{t('notFound.button')} <ArrowRight size={15}/></Link></main>
  }

  const publishedDate = new Intl.DateTimeFormat(i18n.language, { day: 'numeric', month: 'short', year: 'numeric' }).format(new Date(`${article.publishedAt}T00:00:00`))
  const copyArticleLink = async () => {
    try {
      await navigator.clipboard.writeText(window.location.href)
      setCopyStatus('copied')
    } catch {
      setCopyStatus('failed')
    }
  }

  return <main className="article-detail-page">
    <div className="site-container">
      <nav className="breadcrumbs" aria-label={commonT('breadcrumbLabel')}><Link to="/">{commonT('nav.home')}</Link><ChevronRight size={14}/><Link to="/#articles">{t('breadcrumb')}</Link><ChevronRight size={14}/><span aria-current="page">{title}</span></nav>

      <header className="article-detail-header"><span className="article-category">{localized(article.category, i18n.language)}</span><h1>{title}</h1><p className="article-deck">{localized(article.excerpt, i18n.language)}</p><div className="article-meta"><span><CalendarDays size={15}/><time dateTime={article.publishedAt}>{publishedDate}</time></span><span><Clock3 size={15}/>{t('readingTime', { count: article.readingMinutes })}</span><span className="article-author">{t('author')}</span></div></header>

      <figure className="article-hero-figure"><img src={publicAsset(article.image)} alt={localized(article.imageAlt, i18n.language)}/><figcaption>{localized(article.imageCaption, i18n.language)}</figcaption></figure>

      <div className="article-reading-layout">
        <aside className="article-toc" aria-label={t('toc')}><div className="toc-title"><List size={17}/><h2>{t('toc')}</h2></div><nav>{article.sections.map((section, index) => <a href={`#${section.id}`} key={section.id} className={activeSection === section.id ? 'active' : ''} onClick={() => setActiveSection(section.id)}><span>{String(index + 1).padStart(2, '0')}</span>{localized(section.heading, i18n.language)}</a>)}</nav></aside>

        <article className="article-content"><p className="article-introduction">{localized(article.introduction, i18n.language)}</p>{article.sections.map(section => <section className="article-content-section" id={section.id} key={section.id}><h2>{localized(section.heading, i18n.language)}</h2>{section.paragraphs.map((paragraph, index) => <p key={index}>{localized(paragraph, i18n.language)}</p>)}{section.bullets && <ul>{section.bullets.map((bullet, index) => <li key={index}><Check size={16}/><span>{localized(bullet, i18n.language)}</span></li>)}</ul>}{section.subheadings?.map((subheading, index) => <div className="article-subsection" key={index}><h3>{localized(subheading.heading, i18n.language)}</h3>{subheading.paragraphs.map((paragraph, paragraphIndex) => <p key={paragraphIndex}>{localized(paragraph, i18n.language)}</p>)}{subheading.bullets && <ul>{subheading.bullets.map((bullet, bulletIndex) => <li key={bulletIndex}><Check size={16}/><span>{localized(bullet, i18n.language)}</span></li>)}</ul>}</div>)}{section.figure && <figure className="article-inline-figure"><img src={publicAsset(section.figure.image)} alt={localized(section.figure.alt, i18n.language)} loading="lazy"/><figcaption>{localized(section.figure.caption, i18n.language)}</figcaption></figure>}{section.callout && <aside className="article-callout"><span className="callout-mark">!</span><div><h3>{localized(section.callout.title, i18n.language)}</h3><p>{localized(section.callout.text, i18n.language)}</p></div></aside>}</section>)}
          <footer className="article-post-footer"><div className="article-tags"><span>{t('topics')}</span>{article.tags.map((tag, index) => <span className="article-tag" key={index}>{localized(tag, i18n.language)}</span>)}</div><div className="article-share"><span>{t('share')}</span><button onClick={copyArticleLink} aria-label={t('copyLink')}><Copy size={15}/>{copyStatus === 'copied' ? t('copied') : t('copyLink')}</button><a href={`mailto:?subject=${encodeURIComponent(title)}&body=${encodeURIComponent(window.location.href)}`} aria-label={t('emailLabel')}><Share2 size={15}/> {t('emailShare')}</a></div>{copyStatus && <p className={copyStatus === 'copied' ? 'copy-feedback' : 'copy-error'} role="status">{t(copyStatus === 'copied' ? 'copyStatus' : 'copyFailed')}</p>}<Link to="/#articles" className="back-to-articles"><ArrowRight size={15}/> {t('back')}</Link></footer>
        </article>
      </div>

      <section className="related-articles"><div className="related-heading"><div><span className="eyebrow">{t('related.eyebrow')}</span><h2>{t('related.title')}</h2></div><Link to="/#articles" className="text-link">{t('related.all')} <ArrowRight size={14}/></Link></div><div className="article-grid">{relatedArticles.map((related, index) => <Link className="article-card" to={`/kien-thuc/${related.slug}`} key={related.slug}><div className="article-image"><img src={publicAsset(related.image)} alt={localized(related.imageAlt, i18n.language)} loading="lazy"/><span>{localized(related.category, i18n.language)}</span></div><div className="article-copy"><span className="article-index">{t('related.index', { number: `0${index + 1}` })}</span><h3>{localized(related.title, i18n.language)}</h3><p>{localized(related.excerpt, i18n.language)}</p><span className="text-link">{t('related.read')} <ArrowRight size={13}/></span></div></Link>)}</div></section>
    </div>
    <section className="article-bottom-cta"><div className="site-container article-cta-inner"><div><span className="eyebrow light">{t('cta.eyebrow')}</span><h2>{t('cta.title')}</h2><p>{t('cta.description')}</p></div><Link to="/#quote" className="button button-red">{t('cta.button')} <ArrowRight size={16}/></Link></div></section>
  </main>
}
