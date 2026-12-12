export type ProductDetailCopy = {
  description: string
  overview: string
  highlights: string[]
  applications: { title: string; note: string; image: string }[]
  gallery: string[]
  materials?: string[]
  customization: string
}

const trayGallery = ['/images/foam-tray.svg', '/images/packaging-materials.svg', '/images/factory.svg']

// Only information supported by the supplied homepage brief is included here.
// Dimensions, density, specifications and certifications need customer confirmation.
export const productDetailCopy: Record<string, ProductDetailCopy> = {
  'khay-xop-epe-dinh-hinh': {
    overview: 'Lòng khay được thiết kế theo hình dạng sản phẩm để giữ các chi tiết cố định trong quá trình lưu kho và vận chuyển.',
    description: 'Khay xốp EPE định hình được làm theo mẫu sản phẩm hoặc bản vẽ khách hàng cung cấp. KDH Pack tiếp nhận thông tin, trao đổi phương án bố trí lòng khay và có thể làm mẫu để khách hàng thử với hàng thực tế trước khi đặt số lượng.',
    highlights: [
      'Thiết kế lòng khay theo mẫu hoặc bản vẽ sản phẩm.',
      'Bố trí vị trí giữ chi tiết theo yêu cầu đóng gói.',
      'Có thể làm mẫu thử trước khi xác nhận đặt hàng.',
    ],
    applications: [
      { title: 'Linh kiện công nghiệp', note: 'Ứng dụng tham khảo · cần xác nhận theo sản phẩm thực tế', image: '/images/foam-tray.svg' },
      { title: 'Thiết bị và cụm chi tiết', note: 'Ứng dụng tham khảo · cần xác nhận theo sản phẩm thực tế', image: '/images/factory.svg' },
      { title: 'Đóng gói trong thùng carton', note: 'Ứng dụng tham khảo · cần xác nhận theo sản phẩm thực tế', image: '/images/packaging-materials.svg' },
    ],
    gallery: trayGallery,
    materials: ['Xốp EPE (theo tên sản phẩm trong danh mục)'],
    customization: 'Kích thước, bố trí lòng khay và số lượng cần được xác nhận theo mẫu hoặc bản vẽ của khách hàng.',
  },
}

export const generalProductCopy: ProductDetailCopy = {
  overview: 'Sản phẩm được lựa chọn theo loại hàng, yêu cầu bảo vệ và quy cách đóng gói của nhà máy.',
  description: 'KDH Pack trao đổi yêu cầu dựa trên thông tin sản phẩm, mẫu hoặc bản vẽ khách hàng cung cấp. Chi tiết quy cách và khả năng đáp ứng sẽ được xác nhận trong quá trình tư vấn.',
  highlights: [
    'Tư vấn dựa trên thông tin đóng gói khách hàng cung cấp.',
    'Quy cách sản phẩm được xác nhận trước khi báo giá.',
    'Có thể kết hợp với các vật tư đóng gói khác trong danh mục KDH Pack.',
  ],
  applications: [
    { title: 'Đóng gói tại nhà máy', note: 'Minh họa tham khảo · ứng dụng cần xác nhận', image: '/images/factory.svg' },
    { title: 'Bảo vệ sản phẩm trong kiện hàng', note: 'Minh họa tham khảo · ứng dụng cần xác nhận', image: '/images/pallet-protection.svg' },
    { title: 'Kết hợp vật tư đóng gói', note: 'Minh họa tham khảo · ứng dụng cần xác nhận', image: '/images/packaging-materials.svg' },
  ],
  gallery: ['/images/packaging-materials.svg', '/images/pallet-protection.svg', '/images/factory.svg'],
  customization: 'Thông số, vật liệu, kích thước và điều kiện sử dụng sẽ được xác nhận theo nhu cầu thực tế.',
}
