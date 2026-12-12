export type ProductGroup = {
  id: string
  number: string
  name: string
  description: string
  items: { name: string; image: string; slug: string }[]
}

const illustrations = ['/images/foam-tray.svg', '/images/pallet-protection.svg', '/images/packaging-materials.svg']
let illustrationIndex = 0
const photo = (_id: string, _width = 640) => illustrations[illustrationIndex++ % illustrations.length]

export const productGroups: ProductGroup[] = [
  {
    id: 'foam-trays', number: '01', name: 'Khay xốp định hình',
    description: 'Lòng khay cắt theo hình dạng sản phẩm bằng xốp EPE, EVA, PU hoặc xốp chống tĩnh điện. Giữ từng chi tiết cố định, chống va đập, rung và trầy xước.',
    items: [
      { name: 'Khay xốp EPE định hình', slug: 'khay-xop-epe-dinh-hinh', image: photo('photo-1586528116311-ad8dd3c8310d') },
      { name: 'Khay xốp EVA định hình', slug: 'khay-xop-eva-dinh-hinh', image: photo('photo-1605600659873-d808a13e4d9a') },
      { name: 'Khay xốp chống tĩnh điện', slug: 'khay-xop-chong-tinh-dien', image: photo('photo-1581092160562-40aa08e78837') },
      { name: 'Xốp chèn góc, lót thùng', slug: 'xop-chen-goc-lot-thung', image: photo('photo-1601598851547-4302969d0614') },
      { name: 'Khay xốp PU định hình', slug: 'khay-xop-pu-dinh-hinh', image: photo('photo-1581092335878-2d9ff86ca2bf') },
      { name: 'Khay EVA chống rung', slug: 'khay-eva-chong-rung', image: photo('photo-1581092580497-e0d23cbdf1dc') },
      { name: 'Khay EPE lót thùng carton', slug: 'khay-epe-lot-thung-carton', image: photo('photo-1607082349566-187342175e2f') },
      { name: 'Mút PU chống tĩnh điện', slug: 'mut-pu-chong-tinh-dien', image: photo('photo-1581092795360-fd1ca04f0952') },
    ],
  },
  {
    id: 'cargo-protection', number: '02', name: 'Bảo vệ hàng hóa',
    description: 'Nẹp góc, bo góc, dây đai, màng PE và túi khí chèn hàng giữ kiện hàng chắc, hạn chế móp cạnh và xô lệch khi xếp chồng, vận chuyển.',
    items: [
      { name: 'Nẹp góc giấy', slug: 'nep-goc-giay', image: photo('photo-1605600659873-d808a13e4d9a') },
      { name: 'Dây đai', slug: 'day-dai', image: photo('photo-1586528116311-ad8dd3c8310d') },
      { name: 'Màng PE quấn pallet', slug: 'mang-pe-quan-pallet', image: photo('photo-1587293852726-70cdb56c2866') },
      { name: 'Bo góc', slug: 'bo-goc', image: photo('photo-1601598851547-4302969d0614') },
      { name: 'Túi khí chèn hàng', slug: 'tui-khi-chen-hang', image: photo('photo-1607082349566-187342175e2f') },
      { name: 'Túi khí chống tĩnh điện', slug: 'tui-khi-chong-tinh-dien', image: photo('photo-1581092160562-40aa08e78837') },
      { name: 'Tấm carton dán xốp EPE', slug: 'tam-carton-dan-xop-epe', image: photo('photo-1605600659873-d808a13e4d9a') },
      { name: 'Xốp PE foam cuộn, tấm', slug: 'xop-pe-foam-cuon-tam', image: photo('photo-1601598851547-4302969d0614') },
    ],
  },
  {
    id: 'packaging', number: '03', name: 'Vật tư đóng gói',
    description: 'Băng keo, thùng carton, hộp giấy, tem nhãn, túi xốp và vách ngăn danpla đi kèm, một đầu mối cho cả bộ vật tư đóng gói.',
    items: [
      { name: 'Băng keo trong, đục, in logo', slug: 'bang-keo-trong-duc-in-logo', image: photo('photo-1607082349566-187342175e2f') },
      { name: 'Thùng carton', slug: 'thung-carton', image: photo('photo-1586528116311-ad8dd3c8310d') },
      { name: 'Tem nhãn', slug: 'tem-nhan', image: photo('photo-1601598851547-4302969d0614') },
      { name: 'Túi xốp', slug: 'tui-xop', image: photo('photo-1605600659873-d808a13e4d9a') },
      { name: 'Hộp giấy gấp', slug: 'hop-giay-gap', image: photo('photo-1587293852726-70cdb56c2866') },
      { name: 'Băng keo 2 mặt mút xốp', slug: 'bang-keo-2-mat-mut-xop', image: photo('photo-1581092580497-e0d23cbdf1dc') },
      { name: 'Tấm nhựa danpla, vách ngăn', slug: 'tam-nhua-danpla-vach-ngan', image: photo('photo-1581092335878-2d9ff86ca2bf') },
      { name: 'Tem nhãn chống tĩnh điện', slug: 'tem-nhan-chong-tinh-dien', image: photo('photo-1581092795360-fd1ca04f0952') },
    ],
  },
]

export const articles = [
  { title: 'Khay xốp định hình: chọn vật liệu EPE, EVA hay PU?', excerpt: 'So sánh ba loại xốp theo độ cứng, bề mặt và loại sản phẩm cần bảo vệ...', image: photo('photo-1581092160562-40aa08e78837', 900), category: 'VẬT LIỆU ĐÓNG GÓI' },
  { title: 'Khay chống tĩnh điện cho linh kiện điện tử: khi nào cần?', excerpt: 'Những dấu hiệu cho thấy dây chuyền của bạn cần khay ESD...', image: photo('photo-1581092580497-e0d23cbdf1dc', 900), category: 'GIẢI PHÁP NHÀ MÁY' },
  { title: 'Nẹp góc giấy và dây đai: giữ pallet chắc khi vận chuyển', excerpt: 'Cách kết hợp nẹp góc và dây đai để hạn chế móp cạnh thùng...', image: photo('photo-1587293852726-70cdb56c2866', 900), category: 'KIẾN THỨC' },
]
