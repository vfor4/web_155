import { Link } from 'react-router-dom'

export function SiteFooter() {
  return <footer className="footer"><div className="site-container"><div className="footer-main"><div className="footer-brand"><Link to="/" className="brand brand-light"><span className="brand-mark"><i/><i/><i/></span><span><b>KDH</b><small>PACK</small></span></Link><p>Công ty TNHH Khoa Đông Hải</p><span>Giải pháp đóng gói cho nhà máy</span></div><div><h4>VĂN PHÒNG</h4><p>[ĐỊA CHỈ VĂN PHÒNG]<br/>TP. Hồ Chí Minh</p></div><div><h4>KHO HÀNG</h4><p>[ĐỊA CHỈ KHO]<br/>Bình Dương</p></div><div><h4>LIÊN HỆ</h4><p>Hotline: [SỐ HOTLINE]<br/>[EMAIL]</p><div className="social-links"><Link to="/#quote">Zalo</Link><a href="mailto:info@kdhpack.vn">Email</a></div></div></div><div className="copyright"><span>© 2026 Công ty TNHH Khoa Đông Hải · MST [MÃ SỐ THUẾ]</span><span>Built to protect.</span></div></div></footer>
}
