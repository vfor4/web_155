import { useState } from 'react'
import { Link, useParams } from 'react-router-dom'
import { ArrowRight, Check, ChevronRight, ClipboardList, Layers3, Ruler, ShieldCheck } from 'lucide-react'
import { productGroups } from '../data/homepage'
import { generalProductCopy, productDetailCopy } from '../data/productDetails'

const groupLabels: Record<string, string> = {
  'foam-trays': 'Khay xốp định hình',
  'cargo-protection': 'Bảo vệ hàng hóa',
  packaging: 'Vật tư đóng gói',
}

export function ProductDetailPage() {
  const { slug = '' } = useParams()
  const group = productGroups.find(category => category.items.some(item => item.slug === slug))
  const product = group?.items.find(item => item.slug === slug)
  const [activeImage, setActiveImage] = useState(0)

  if (!product || !group) {
    return <main className="not-found site-container"><span className="eyebrow">SẢN PHẨM</span><h1>Không tìm thấy sản phẩm</h1><p>Vui lòng quay lại danh mục để chọn sản phẩm khác.</p><Link to="/#products" className="button button-blue">XEM SẢN PHẨM <ArrowRight size={15}/></Link></main>
  }

  const detail = productDetailCopy[slug] ?? generalProductCopy
  const relatedProducts = group.items.filter(item => item.slug !== product.slug).slice(0, 4)
  const gallery = [product.image, ...detail.gallery.filter(image => image !== product.image)].slice(0, 3)

  return <main className="product-detail-page">
    <div className="site-container">
      <nav className="breadcrumbs" aria-label="Breadcrumb"><Link to="/">Trang chủ</Link><ChevronRight size={14}/><Link to="/#products">Sản phẩm</Link><ChevronRight size={14}/><Link to={`/#${group.id}`}>{groupLabels[group.id]}</Link><ChevronRight size={14}/><span aria-current="page">{product.name}</span></nav>

      <section className="detail-overview">
        <div className="detail-gallery">
          <div className="detail-main-image"><img src={gallery[activeImage]} alt={`${product.name} - hình minh họa ${activeImage + 1}`}/><span className="illustration-tag">HÌNH MINH HỌA</span></div>
          <div className="detail-thumbnails" aria-label="Chọn hình ảnh sản phẩm">{gallery.map((image, index) => <button key={image} className={activeImage === index ? 'active' : ''} aria-label={`Xem hình minh họa ${index + 1}`} aria-pressed={activeImage === index} onClick={() => setActiveImage(index)}><img src={image} alt=""/></button>)}</div>
          <p className="image-disclaimer">Hình ảnh minh họa cho bố cục và loại sản phẩm. Mẫu thực tế được xác nhận theo yêu cầu.</p>
        </div>
        <div className="detail-summary"><span className="eyebrow">{groupLabels[group.id]}</span><h1>{product.name}</h1><p className="detail-lead">{detail.overview}</p><ul className="summary-benefits">{detail.highlights.map(item => <li key={item}><Check size={16}/>{item}</li>)}</ul><div className="summary-meta"><div><span>Danh mục</span><b>{groupLabels[group.id]}</b></div>{detail.materials && <div><span>Vật liệu</span><b>{detail.materials[0]}</b></div>}<div><span>Quy cách</span><b>Xác nhận theo mẫu / bản vẽ</b></div></div><Link to="/#quote" className="button button-red detail-cta">YÊU CẦU BÁO GIÁ <ArrowRight size={16}/></Link><p className="summary-contact">Cần tư vấn nhanh? <a href="tel:02800000000">Liên hệ KDH Pack</a></p></div>
      </section>

      <section className="detail-description"><div className="detail-section-heading"><span className="eyebrow">THÔNG TIN SẢN PHẨM</span><h2>Mô tả sản phẩm</h2></div><div className="description-content"><p>{detail.description}</p><div className="customization-note"><ClipboardList size={23}/><div><h3>Thông tin quy cách</h3><p>{detail.customization}</p><span>Chi tiết kỹ thuật được xác nhận trong quá trình tư vấn.</span></div></div></div></section>

      <section className="detail-features"><div className="detail-section-heading"><span className="eyebrow">THIẾT KẾ THEO NHU CẦU</span><h2>Đặc điểm và lợi ích</h2><p>Các điểm dưới đây mô tả cách KDH Pack phối hợp để xác định giải pháp phù hợp cho đơn hàng.</p></div><div className="detail-feature-grid">{detail.highlights.map((item, index) => { const Icon = [Layers3, ShieldCheck, Ruler][index % 3]; return <article className="detail-feature-card" key={item}><span className="feature-icon"><Icon size={22}/></span><span className="feature-num">0{index + 1}</span><h3>{['Thiết kế theo mẫu','Trao đổi rõ quy cách','Thử mẫu trước khi đặt'][index % 3]}</h3><p>{item}</p></article> })}</div></section>

      <section className="detail-applications"><div className="detail-section-heading"><span className="eyebrow">ỨNG DỤNG THAM KHẢO</span><h2>Đóng gói theo từng sản phẩm</h2><p>Phạm vi sử dụng cần được xác nhận theo đặc tính và cách đóng gói của từng mặt hàng.</p></div><div className="application-grid">{detail.applications.map(application => <article className="application-card" key={application.title}><img src={application.image} alt="" loading="lazy"/><div><h3>{application.title}</h3><p>{application.note}</p></div></article>)}</div></section>

      <section className="related-products"><div className="related-heading"><div><span className="eyebrow">CÙNG DANH MỤC</span><h2>Sản phẩm liên quan</h2></div><Link to={`/#${group.id}`} className="text-link">XEM DANH MỤC <ArrowRight size={14}/></Link></div><div className="related-grid">{relatedProducts.map(item => <Link to={`/san-pham/${item.slug}`} className="product-card" key={item.slug}><div className="product-image"><img src={item.image} alt={item.name} loading="lazy"/></div><div className="product-info"><h3>{item.name}</h3><span className="text-link">XEM CHI TIẾT <ArrowRight size={12}/></span></div></Link>)}</div></section>
    </div>
    <section className="detail-bottom-cta"><div className="site-container detail-bottom-inner"><div><span className="eyebrow light">KDH PACK · BUILT TO PROTECT</span><h2>Đang tìm giải pháp phù hợp cho sản phẩm của bạn?</h2><p>Gửi mẫu, bản vẽ hoặc thông tin đóng gói để đội ngũ KDH Pack tư vấn.</p></div><Link to="/#quote" className="button button-red">NHẬN TƯ VẤN <ArrowRight size={16}/></Link></div></section>
  </main>
}
