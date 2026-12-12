import { useState } from 'react'
import { Link } from 'react-router-dom'
import { ChevronDown, Mail, Menu, Phone, Search, X } from 'lucide-react'

export function SiteHeader() {
  const [open, setOpen] = useState(false)
  return <>
    <div className="topbar"><div className="site-container topbar-inner"><span>BUILT TO PROTECT · KHAY XỐP ĐỊNH HÌNH & BẢO VỆ HÀNG HÓA</span><div><a href="tel:02800000000"><Phone size={12}/> [SỐ HOTLINE]</a><a href="mailto:info@kdhpack.vn"><Mail size={12}/> [EMAIL]</a><span>VI</span><span>EN</span></div></div></div>
    <header className="site-header"><div className="site-container header-inner">
      <Link to="/" className="brand" aria-label="KDH Pack trang chủ"><span className="brand-mark"><i/><i/><i/></span><span><b>KDH</b><small>PACK</small></span></Link>
      <button className="mobile-menu grid" onClick={() => setOpen(!open)} aria-label={open ? 'Đóng menu' : 'Mở menu'}>{open ? <X/> : <Menu/>}</button>
      <nav className={open ? 'main-nav is-open' : 'main-nav'}>
        <Link to="/#products" onClick={() => setOpen(false)}>Sản phẩm <ChevronDown size={12}/></Link><Link to="/#about" onClick={() => setOpen(false)}>Giới thiệu <ChevronDown size={12}/></Link><Link to="/#process" onClick={() => setOpen(false)}>Giải pháp ngành <ChevronDown size={12}/></Link><Link to="/#articles" onClick={() => setOpen(false)}>Kiến thức <ChevronDown size={12}/></Link><Link to="/#quote" onClick={() => setOpen(false)}>Liên hệ</Link>
        <button className="search-button" aria-label="Tìm kiếm"><Search size={15}/></button>
      </nav>
    </div></header>
  </>
}
