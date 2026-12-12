import type { LocalizedText } from '../i18n/localized'

export type ProductGroup = {
  id: string
  number: string
  name: LocalizedText
  description: LocalizedText
  items: { name: LocalizedText; image: string; slug: string }[]
}

const text = (vi: string, en: string): LocalizedText => ({ vi, en })

const illustrations = ['/images/foam-tray.svg', '/images/pallet-protection.svg', '/images/packaging-materials.svg']
let illustrationIndex = 0
const photo = (_id: string, _width = 640) => illustrations[illustrationIndex++ % illustrations.length]

export const productGroups: ProductGroup[] = [
  {
    id: 'foam-trays', number: '01', name: text('Khay xốp định hình', 'Custom Foam Trays'),
    description: text('Lòng khay cắt theo hình dạng sản phẩm bằng xốp EPE, EVA, PU hoặc xốp chống tĩnh điện. Giữ từng chi tiết cố định, chống va đập, rung và trầy xước.', 'Inserts are shaped to fit products using EPE, EVA, PU or anti-static foam options. They help keep each item in place and protect it during storage and transit.'),
    items: [
      { name: text('Khay xốp EPE định hình', 'Custom EPE Foam Tray'), slug: 'khay-xop-epe-dinh-hinh', image: photo('photo-1586528116311-ad8dd3c8310d') },
      { name: text('Khay xốp EVA định hình', 'Custom EVA Foam Tray'), slug: 'khay-xop-eva-dinh-hinh', image: photo('photo-1605600659873-d808a13e4d9a') },
      { name: text('Khay xốp chống tĩnh điện', 'Anti-Static Foam Tray'), slug: 'khay-xop-chong-tinh-dien', image: photo('photo-1581092160562-40aa08e78837') },
      { name: text('Xốp chèn góc, lót thùng', 'Corner Inserts & Carton Liners'), slug: 'xop-chen-goc-lot-thung', image: photo('photo-1601598851547-4302969d0614') },
      { name: text('Khay xốp PU định hình', 'Custom PU Foam Tray'), slug: 'khay-xop-pu-dinh-hinh', image: photo('photo-1581092335878-2d9ff86ca2bf') },
      { name: text('Khay EVA chống rung', 'EVA Vibration-Control Tray'), slug: 'khay-eva-chong-rung', image: photo('photo-1581092580497-e0d23cbdf1dc') },
      { name: text('Khay EPE lót thùng carton', 'EPE Carton Insert'), slug: 'khay-epe-lot-thung-carton', image: photo('photo-1607082349566-187342175e2f') },
      { name: text('Mút PU chống tĩnh điện', 'Anti-Static PU Foam'), slug: 'mut-pu-chong-tinh-dien', image: photo('photo-1581092795360-fd1ca04f0952') },
    ],
  },
  {
    id: 'cargo-protection', number: '02', name: text('Bảo vệ hàng hóa', 'Cargo Protection'),
    description: text('Nẹp góc, bo góc, dây đai, màng PE và túi khí chèn hàng giữ kiện hàng chắc, hạn chế móp cạnh và xô lệch khi xếp chồng, vận chuyển.', 'Paper edge protectors, corner guards, strapping, PE film and dunnage bags help secure loads and reduce shifting or carton edge damage in handling and transit.'),
    items: [
      { name: text('Nẹp góc giấy', 'Paper Edge Protector'), slug: 'nep-goc-giay', image: photo('photo-1605600659873-d808a13e4d9a') },
      { name: text('Dây đai', 'Strapping'), slug: 'day-dai', image: photo('photo-1586528116311-ad8dd3c8310d') },
      { name: text('Màng PE quấn pallet', 'Pallet Stretch Film'), slug: 'mang-pe-quan-pallet', image: photo('photo-1587293852726-70cdb56c2866') },
      { name: text('Bo góc', 'Corner Guards'), slug: 'bo-goc', image: photo('photo-1601598851547-4302969d0614') },
      { name: text('Túi khí chèn hàng', 'Dunnage Air Bags'), slug: 'tui-khi-chen-hang', image: photo('photo-1607082349566-187342175e2f') },
      { name: text('Túi khí chống tĩnh điện', 'Anti-Static Air Bags'), slug: 'tui-khi-chong-tinh-dien', image: photo('photo-1581092160562-40aa08e78837') },
      { name: text('Tấm carton dán xốp EPE', 'EPE-Lined Carton Sheets'), slug: 'tam-carton-dan-xop-epe', image: photo('photo-1605600659873-d808a13e4d9a') },
      { name: text('Xốp PE foam cuộn, tấm', 'PE Foam Rolls & Sheets'), slug: 'xop-pe-foam-cuon-tam', image: photo('photo-1601598851547-4302969d0614') },
    ],
  },
  {
    id: 'packaging', number: '03', name: text('Vật tư đóng gói', 'Packaging Supplies'),
    description: text('Băng keo, thùng carton, hộp giấy, tem nhãn, túi xốp và vách ngăn danpla đi kèm, một đầu mối cho cả bộ vật tư đóng gói.', 'Source tape, corrugated cartons, paper boxes, labels, foam bags and Danpla dividers together through one packaging supplier.'),
    items: [
      { name: text('Băng keo trong, đục, in logo', 'Clear, Opaque & Custom-Printed Tape'), slug: 'bang-keo-trong-duc-in-logo', image: photo('photo-1607082349566-187342175e2f') },
      { name: text('Thùng carton', 'Corrugated Cartons'), slug: 'thung-carton', image: photo('photo-1586528116311-ad8dd3c8310d') },
      { name: text('Tem nhãn', 'Labels'), slug: 'tem-nhan', image: photo('photo-1601598851547-4302969d0614') },
      { name: text('Túi xốp', 'Foam Bags'), slug: 'tui-xop', image: photo('photo-1605600659873-d808a13e4d9a') },
      { name: text('Hộp giấy gấp', 'Folding Paper Boxes'), slug: 'hop-giay-gap', image: photo('photo-1587293852726-70cdb56c2866') },
      { name: text('Băng keo 2 mặt mút xốp', 'Double-Sided Foam Tape'), slug: 'bang-keo-2-mat-mut-xop', image: photo('photo-1581092580497-e0d23cbdf1dc') },
      { name: text('Tấm nhựa danpla, vách ngăn', 'Danpla Sheets & Dividers'), slug: 'tam-nhua-danpla-vach-ngan', image: photo('photo-1581092335878-2d9ff86ca2bf') },
      { name: text('Tem nhãn chống tĩnh điện', 'Anti-Static Labels'), slug: 'tem-nhan-chong-tinh-dien', image: photo('photo-1581092795360-fd1ca04f0952') },
    ],
  },
]
