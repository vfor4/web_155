import type { LocalizedText } from '../i18n/localized'

export type ProductDetailCopy = {
  description: LocalizedText
  overview: LocalizedText
  highlights: LocalizedText[]
  applications: { title: LocalizedText; note: LocalizedText; image: string }[]
  gallery: string[]
  materials?: LocalizedText[]
  customization: LocalizedText
}

const text = (vi: string, en: string): LocalizedText => ({ vi, en })
const trayGallery = ['/images/foam-tray.svg', '/images/packaging-materials.svg', '/images/factory.svg']

// Only information supported by the supplied homepage brief is included here.
// Dimensions, density, specifications and certifications need customer confirmation.
export const productDetailCopy: Record<string, ProductDetailCopy> = {
  'khay-xop-epe-dinh-hinh': {
    overview: text('Lòng khay được thiết kế theo hình dạng sản phẩm để giữ các chi tiết cố định trong quá trình lưu kho và vận chuyển.', 'The tray insert is designed around the product shape to keep components in place during storage and transit.'),
    description: text('Khay xốp EPE định hình được làm theo mẫu sản phẩm hoặc bản vẽ khách hàng cung cấp. KDH Pack tiếp nhận thông tin, trao đổi phương án bố trí lòng khay và có thể làm mẫu để khách hàng thử với hàng thực tế trước khi đặt số lượng.', 'Custom EPE foam trays are developed from a customer-provided product sample or drawing. KDH Pack reviews the requirements, discusses the insert layout, and can prepare a sample for evaluation with the actual product before an order is placed.'),
    highlights: [
      text('Thiết kế lòng khay theo mẫu hoặc bản vẽ sản phẩm.', 'Tray layout based on a product sample or drawing.'),
      text('Bố trí vị trí giữ chi tiết theo yêu cầu đóng gói.', 'Insert positions discussed around the packaging requirements.'),
      text('Có thể làm mẫu thử trước khi xác nhận đặt hàng.', 'A sample can be reviewed before confirming an order.'),
    ],
    applications: [
      { title: text('Linh kiện công nghiệp', 'Industrial components'), note: text('Ứng dụng tham khảo · cần xác nhận theo sản phẩm thực tế', 'Example application · confirm against the actual product'), image: '/images/foam-tray.svg' },
      { title: text('Thiết bị và cụm chi tiết', 'Equipment and component sets'), note: text('Ứng dụng tham khảo · cần xác nhận theo sản phẩm thực tế', 'Example application · confirm against the actual product'), image: '/images/factory.svg' },
      { title: text('Đóng gói trong thùng carton', 'Carton packaging'), note: text('Ứng dụng tham khảo · cần xác nhận theo sản phẩm thực tế', 'Example application · confirm against the actual product'), image: '/images/packaging-materials.svg' },
    ],
    gallery: trayGallery,
    materials: [text('Xốp EPE (theo tên sản phẩm trong danh mục)', 'EPE foam (as named in the product catalog)')],
    customization: text('Kích thước, bố trí lòng khay và số lượng cần được xác nhận theo mẫu hoặc bản vẽ của khách hàng.', 'Dimensions, insert layout and quantity must be confirmed from the customer sample or drawing.'),
  },
}

export const generalProductCopy: ProductDetailCopy = {
  overview: text('Sản phẩm được lựa chọn theo loại hàng, yêu cầu bảo vệ và quy cách đóng gói của nhà máy.', 'Product selection is discussed around the item, protection requirements and the facility’s packaging process.'),
  description: text('KDH Pack trao đổi yêu cầu dựa trên thông tin sản phẩm, mẫu hoặc bản vẽ khách hàng cung cấp. Chi tiết quy cách và khả năng đáp ứng sẽ được xác nhận trong quá trình tư vấn.', 'KDH Pack reviews requirements using the product information, sample or drawing provided by the customer. Configuration details and feasibility are confirmed during consultation.'),
  highlights: [
    text('Tư vấn dựa trên thông tin đóng gói khách hàng cung cấp.', 'Consultation based on packaging information from the customer.'),
    text('Quy cách sản phẩm được xác nhận trước khi báo giá.', 'Product configuration is confirmed before quotation.'),
    text('Có thể kết hợp với các vật tư đóng gói khác trong danh mục KDH Pack.', 'Can be considered alongside other KDH Pack packaging supplies.'),
  ],
  applications: [
    { title: text('Đóng gói tại nhà máy', 'Factory packaging'), note: text('Minh họa tham khảo · ứng dụng cần xác nhận', 'Illustrative example · confirm the application'), image: '/images/factory.svg' },
    { title: text('Bảo vệ sản phẩm trong kiện hàng', 'Protection within a shipping load'), note: text('Minh họa tham khảo · ứng dụng cần xác nhận', 'Illustrative example · confirm the application'), image: '/images/pallet-protection.svg' },
    { title: text('Kết hợp vật tư đóng gói', 'Combined packaging supplies'), note: text('Minh họa tham khảo · ứng dụng cần xác nhận', 'Illustrative example · confirm the application'), image: '/images/packaging-materials.svg' },
  ],
  gallery: ['/images/packaging-materials.svg', '/images/pallet-protection.svg', '/images/factory.svg'],
  customization: text('Thông số, vật liệu, kích thước và điều kiện sử dụng sẽ được xác nhận theo nhu cầu thực tế.', 'Specifications, material, dimensions and conditions of use are confirmed against the actual requirements.'),
}
