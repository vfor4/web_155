import { useEffect, useState } from 'react'
import { Link, Route, Routes, useLocation } from 'react-router-dom'
import { ArrowRight, Check, ChevronLeft, ChevronRight, Factory, Box, PackageCheck, Phone } from 'lucide-react'
import { articles, productGroups } from './data/homepage'
import { ProductDetailPage } from './pages/ProductDetailPage'
import { SiteHeader } from './components/SiteHeader'
import { SiteFooter } from './components/SiteFooter'

const heroImages = [
  '/images/hero-warehouse.svg',
  '/images/factory.svg',
]

function Hero() {
  const [active, setActive] = useState(0)
  const move = (direction: number) => setActive((active + direction + heroImages.length) % heroImages.length)
  return <section id="top" className="hero" style={{ backgroundImage: `linear-gradient(90deg, rgba(5,28,67,.72), rgba(6,35,82,.17)), url(${heroImages[active]})` }}>
    <div className="site-container hero-content"><span className="eyebrow light">GIẢI PHÁP ĐÓNG GÓI CÔNG NGHIỆP</span><h1>Bảo vệ sản phẩm<br/>trên mọi hành trình</h1><p>Khay xốp định hình và vật tư đóng gói thiết kế theo nhu cầu nhà máy của bạn.</p><a href="#quote" className="button button-red">NHẬN TƯ VẤN <ArrowRight size={16}/></a></div>
    <button className="hero-arrow previous" aria-label="Ảnh trước" onClick={() => move(-1)}><ChevronLeft/></button><button className="hero-arrow next" aria-label="Ảnh tiếp" onClick={() => move(1)}><ChevronRight/></button><div className="hero-dots">{heroImages.map((_, i) => <button aria-label={`Ảnh ${i + 1}`} className={i === active ? 'selected' : ''} onClick={() => setActive(i)} key={i}/>)}</div>
  </section>
}

function SectionTitle({ kicker, title }: { kicker?: string; title: string }) {
  return <div className="section-title">{kicker && <span className="eyebrow">{kicker}</span>}<h2>{title}</h2><span className="title-rule"/></div>
}

function About() {
  return <section className="about-section site-container" id="about"><div className="about-copy"><span className="eyebrow">VỀ KDH PACK</span><h2>Khay xốp định hình và vật tư bảo vệ hàng hóa cho nhà máy</h2><p>KDH Pack là thương hiệu của Công ty TNHH Khoa Đông Hải, chuyên khay xốp định hình theo sản phẩm và vật tư bảo vệ hàng hóa: nẹp góc giấy, dây đai, màng PE. Chúng tôi làm việc với doanh nghiệp FDI và nhà máy sản xuất tại miền Nam, từ khâu nhận mẫu, thiết kế lòng khay đến giao hàng định kỳ.</p><ul>{['Nhận mẫu, thiết kế lòng khay theo sản phẩm','Giao hàng định kỳ tới nhà máy','Một đầu mối cho cả bộ vật tư đóng gói'].map(item => <li key={item}><Check size={15}/>{item}</li>)}</ul><a className="button button-blue" href="#quote">TÌM HIỂU THÊM <ArrowRight size={15}/></a></div><div className="about-visual"><img src="/images/factory.svg" alt="Nhà máy sản xuất và đóng gói"/><div className="visual-caption"><Factory size={16}/> ĐỒNG HÀNH CÙNG NHÀ MÁY</div></div></section>
}

const serviceCards = [
  { icon: Box, title: 'Khay xốp định hình', body: 'Lòng khay thiết kế theo hình dạng sản phẩm, giữ cố định và chống va đập, trầy xước khi lưu kho, vận chuyển.' },
  { icon: PackageCheck, title: 'Bảo vệ hàng hóa', body: 'Nẹp góc giấy, dây đai và màng PE giữ kiện hàng chắc, hạn chế móp cạnh thùng khi xếp chồng và bốc xếp.' },
  { icon: Factory, title: 'Vật tư đóng gói', body: 'Băng keo, thùng carton, tem nhãn đi kèm, một đầu mối cho cả bộ vật tư đóng gói.' },
]

function Services() {
  return <section className="services site-container"><SectionTitle kicker="GIẢI PHÁP CỦA CHÚNG TÔI" title="Sản phẩm - dịch vụ"/><div className="service-grid">{serviceCards.map(({icon: Icon, title, body}, i) => <a href="#products" className="service-card" key={title}><span className="service-icon"><Icon size={21}/></span><h3>{title}</h3><p>{body}</p><span className="text-link">XEM SẢN PHẨM <ArrowRight size={13}/></span><span className="service-number">0{i + 1}</span></a>)}</div></section>
}

function ProductSections() {
  return <section id="products" className="products-wrap"><div className="site-container"><div className="products-heading"><SectionTitle title="Sản phẩm nổi bật"/><div className="product-tabs">{productGroups.map(g => <a href={`#${g.id}`} key={g.id}>{g.name}</a>)}</div></div>
    {productGroups.map(group => <section className="product-group" id={group.id} key={group.id}><div className="group-header"><span className="group-number">{group.number}</span><div className="group-heading"><h3>{group.name}</h3><p>{group.description}</p></div><Link to={`/#${group.id}`} className="text-link see-all">XEM TẤT CẢ <ArrowRight size={14}/></Link></div><div className="product-grid">{group.items.map((item, i) => <Link to={`/san-pham/${item.slug}`} className="product-card" key={item.slug}><div className="product-image"><img src={item.image} alt={item.name} loading="lazy"/><span>{String(i + 1).padStart(2, '0')}</span></div><div className="product-info"><h4>{item.name}</h4><span className="text-link">XEM CHI TIẾT <ArrowRight size={12}/></span></div></Link>)}</div></section>)}
  </div></section>
}

function Process() {
  const steps = [
    ['GỬI YÊU CẦU', 'Loại hàng cần đóng gói, ảnh hoặc bản vẽ, kích thước thùng, kiện và số lượng dự kiến.'],
    ['TƯ VẤN & BÁO GIÁ', 'Đề xuất khay định hình, vật tư bảo vệ hàng hóa hoặc vật tư đóng gói phù hợp.'],
    ['MẪU THỬ', 'Làm khay mẫu hoặc gửi mẫu vật tư để thử với hàng thật trước khi đặt số lượng.'],
    ['GIAO HÀNG ĐỊNH KỲ', 'Giao tới nhà máy theo lịch sản xuất, gom nhiều dòng sản phẩm trong cùng một đơn.'],
  ]
  return <section className="process-section" id="process"><div className="site-container"><SectionTitle kicker="TỪ NHU CẦU ĐẾN GIAO HÀNG" title="Quy trình làm việc"/><div className="steps">{steps.map(([title, body], i) => <div className="step" key={title}><span className="step-num">0{i + 1}</span><h3>{title}</h3><p>{body}</p></div>)}</div></div></section>
}

function Articles() {
  return <section id="articles" className="articles-section site-container"><SectionTitle kicker="GÓC KIẾN THỨC" title="Bài viết nổi bật"/><div className="article-grid">{articles.map((article, i) => <a className="article-card" href="#quote" key={article.title}><div className="article-image"><img src={article.image} alt="" loading="lazy"/><span>{article.category}</span></div><div className="article-copy"><span className="article-index">0{i + 1} / KIẾN THỨC KDH</span><h3>{article.title}</h3><p>{article.excerpt}</p><span className="text-link">ĐỌC BÀI VIẾT <ArrowRight size={13}/></span></div></a>)}</div></section>
}

function QuoteForm() {
  const [sent, setSent] = useState(false)
  return <section id="quote" className="quote-section"><div className="site-container quote-layout"><div className="quote-intro"><span className="eyebrow">KẾT NỐI VỚI KDH PACK</span><h2>Yêu cầu báo giá</h2><p>Làm khay định hình: gửi ảnh hoặc bản vẽ sản phẩm, kích thước thùng và số lượng tháng. Bảo vệ hàng hóa: cho biết loại hàng, kích thước kiện hoặc pallet.</p><a href="tel:02800000000" className="quote-phone"><Phone size={17}/> [SỐ HOTLINE]</a></div><form className="quote-form" onSubmit={e => { e.preventDefault(); setSent(true) }}><label>Công ty<input required placeholder="Tên công ty"/></label><label>Người liên hệ<input required placeholder="Họ và tên"/></label><label>Số điện thoại / Zalo<input required type="tel" pattern="[0-9+() -]{8,}" placeholder="09xx xxx xxx"/></label><label>Sản phẩm, số lượng<input required placeholder="VD: Khay EPE, 500 cái/tháng"/></label><label className="message-label">Nội dung yêu cầu<textarea rows={3} placeholder="Chia sẻ thêm về sản phẩm cần đóng gói..."/></label><button className="button button-red submit-button" type="submit">{sent ? 'ĐÃ GỬI YÊU CẦU' : 'GỬI YÊU CẦU'} <ArrowRight size={16}/></button>{sent && <p className="form-success" role="status">Cảm ơn bạn. Đội ngũ KDH Pack sẽ sớm liên hệ tư vấn.</p>}</form></div></section>
}

function HomePage() {
  return <main><Hero/><About/><Services/><ProductSections/><Process/><Articles/><QuoteForm/></main>
}

function NotFound() {
  return <main className="not-found site-container"><span className="eyebrow">KDH PACK</span><h1>Không tìm thấy sản phẩm</h1><p>Đường dẫn có thể đã thay đổi hoặc sản phẩm chưa có trong danh mục.</p><Link to="/" className="button button-blue">VỀ TRANG CHỦ <ArrowRight size={15}/></Link></main>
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
  return <><RouteScrollManager/><SiteHeader/><Routes><Route path="/" element={<HomePage/>}/><Route path="/san-pham/:slug" element={<ProductDetailPage/>}/><Route path="*" element={<NotFound/>}/></Routes><SiteFooter/><a className="floating-contact" href="/#quote" aria-label="Liên hệ nhanh"><Phone size={19}/><span>LIÊN HỆ</span></a></>
}
