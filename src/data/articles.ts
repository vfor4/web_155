import type { LocalizedText } from '../i18n/localized'

export interface ArticleSubheading {
  heading: LocalizedText
  paragraphs: LocalizedText[]
  bullets?: LocalizedText[]
}

export interface ArticleSection {
  id: string
  heading: LocalizedText
  paragraphs: LocalizedText[]
  bullets?: LocalizedText[]
  subheadings?: ArticleSubheading[]
  figure?: { image: string; alt: LocalizedText; caption: LocalizedText }
  callout?: { title: LocalizedText; text: LocalizedText }
}

export interface Article {
  slug: string
  category: LocalizedText
  title: LocalizedText
  excerpt: LocalizedText
  publishedAt: string
  readingMinutes: number
  image: string
  imageAlt: LocalizedText
  imageCaption: LocalizedText
  tags: LocalizedText[]
  introduction: LocalizedText
  sections: ArticleSection[]
}

const text = (vi: string, en: string): LocalizedText => ({ vi, en })

export const articleCatalog: Article[] = [
  {
    slug: 'khay-xop-dinh-hinh-chon-epe-eva-hay-pu',
    category: text('VẬT LIỆU ĐÓNG GÓI', 'PACKAGING MATERIALS'),
    title: text('Khay xốp định hình: chọn vật liệu EPE, EVA hay PU?', 'Custom Foam Trays: Choosing Between EPE, EVA and PU'),
    excerpt: text('So sánh ba loại xốp theo yêu cầu sản phẩm, cách đóng gói và quy trình sử dụng thực tế.', 'Compare these foam options against your product, packaging requirements and real production workflow.'),
    publishedAt: '2026-12-12', readingMinutes: 5,
    image: '/images/foam-tray.svg', imageAlt: text('Hình minh họa một khay xốp định hình', 'Illustration of a custom foam tray'),
    imageCaption: text('Hình minh họa khay có lòng được bố trí theo hình dạng sản phẩm.', 'Illustration of a tray insert arranged around a product shape.'),
    tags: [text('Khay xốp định hình', 'Custom Foam Trays'), text('EPE', 'EPE'), text('EVA', 'EVA'), text('PU', 'PU')],
    introduction: text('Khay xốp định hình thường được phát triển dựa trên hình dạng sản phẩm và cách hàng được đóng gói tại nhà máy. Khi cân nhắc EPE, EVA hay PU, tên vật liệu chỉ là một phần thông tin; mẫu thực tế, yêu cầu bảo vệ và quy trình thao tác mới giúp xác nhận lựa chọn phù hợp.', 'Custom foam trays are developed around the product shape and the way items are packed at the facility. When comparing EPE, EVA and PU, the material name is only one part of the decision. The actual product, protection requirements and handling process help confirm a suitable option.'),
    sections: [
      {
        id: 'bat-dau-tu-san-pham', heading: text('Bắt đầu từ sản phẩm cần đóng gói', 'Start with the product to be packed'),
        paragraphs: [
          text('Trước khi chọn vật liệu, hãy ghi nhận sản phẩm nào cần đặt trong khay, số lượng chi tiết trong mỗi bộ và cách lấy hàng ra ở công đoạn tiếp theo. Những thông tin này giúp xác định vị trí lòng khay, cách phân chia và hình thức đóng gói cần xem xét.', 'Before selecting a material, identify the product, the number of components in each set and how items are removed at the next production step. This information helps define insert positions, compartments and the packaging arrangement to review.'),
          text('Nếu sản phẩm có nhiều phiên bản, nên thống nhất phiên bản mẫu dùng để thiết kế. Kích thước và bố trí cụ thể cần được xác nhận từ mẫu hoặc bản vẽ do khách hàng cung cấp.', 'If the product has multiple versions, agree on which version will be used for design. Dimensions and layout should be confirmed from a customer-provided sample or drawing.'),
        ],
        bullets: [text('Mẫu sản phẩm hoặc bản vẽ hiện hành.', 'A current product sample or drawing.'), text('Số lượng chi tiết trong mỗi khay và cách xếp vào thùng.', 'The number of components per tray and how they are packed into the carton.'), text('Các yêu cầu đóng gói nội bộ cần được bộ phận liên quan xác nhận.', 'Any internal packaging requirements confirmed by the relevant team.')],
        figure: { image: '/images/foam-tray.svg', alt: text('Khay minh họa với các vị trí đặt chi tiết', 'Illustration of a tray with component positions'), caption: text('Bố trí lòng khay cần bám theo sản phẩm và cách thao tác thực tế.', 'The insert layout should reflect the product and its actual handling process.') },
      },
      {
        id: 'so-sanh-vat-lieu', heading: text('So sánh vật liệu bằng cùng một bộ tiêu chí', 'Compare materials against the same criteria'),
        paragraphs: [
          text('Không nên chọn chỉ dựa trên tên vật liệu hoặc một đặc tính riêng lẻ. Hãy trao đổi với nhà cung cấp về các lựa chọn EPE, EVA hoặc PU đang được cân nhắc, sau đó xem mẫu cùng với sản phẩm thực tế và bao bì ngoài.', 'Avoid choosing based only on a material name or a single characteristic. Discuss the EPE, EVA or PU options under consideration with your supplier, then review a sample with the actual product and outer packaging.'),
          text('Cách đối chiếu hữu ích là kiểm tra sản phẩm có đặt vào và lấy ra thuận tiện không, lòng khay có đúng vị trí mong muốn không, và mẫu có phù hợp với thao tác đóng gói hiện tại không. Mức phù hợp cuối cùng cần được các bên thống nhất trên mẫu.', 'A practical review checks whether the product can be placed and removed as intended, whether the insert positions match the requirement, and whether the sample fits the current packing workflow. Confirm the final choice using an agreed sample.'),
        ],
        subheadings: [
          { heading: text('Đánh giá trên mẫu thực tế', 'Review with the actual product'), paragraphs: [text('Đặt đúng sản phẩm vào mẫu, quan sát các điểm tiếp xúc và thử quy trình thao tác thường ngày. Ghi lại điểm cần điều chỉnh trước khi chốt quy cách.', 'Place the actual product in the sample, review contact points and try the normal handling steps. Record any changes needed before confirming the configuration.')] },
          { heading: text('Xác nhận yêu cầu kỹ thuật', 'Confirm technical requirements'), paragraphs: [text('Nếu cần tiêu chí kỹ thuật cụ thể, hãy cung cấp yêu cầu của nhà máy để nhà cung cấp xác nhận bằng tài liệu phù hợp. Không suy ra thông số từ tên vật liệu.', 'If specific technical criteria are required, share the facility’s requirements and ask the supplier to confirm them in suitable documentation. Do not infer specifications from a material name.')] },
        ],
        callout: { title: text('Lưu ý', 'Please note'), text: text('Thông số, tính chất vật liệu và tiêu chí nghiệm thu cần được xác nhận riêng theo mẫu hàng và yêu cầu của khách hàng.', 'Specifications, material properties and acceptance criteria must be confirmed against the product sample and customer requirements.') },
      },
      {
        id: 'thu-mau-va-hieu-chinh', heading: text('Thử mẫu và hiệu chỉnh trước khi đặt số lượng', 'Review and adjust a sample before ordering'),
        paragraphs: [
          text('Mẫu thử giúp các bên kiểm tra thiết kế lòng khay với sản phẩm thật trước khi đặt số lượng. Trong lần kiểm tra, nên thử toàn bộ thao tác xếp hàng, lấy hàng và đưa khay vào thùng carton như trong quy trình làm việc.', 'A sample lets both parties review the insert design with the actual product before ordering. During the review, try the full packing and unpacking process, including placing the tray into its carton.'),
          text('Nếu cần sửa vị trí hoặc hình dạng lòng khay, hãy ghi nhận rõ trên mẫu hoặc bản vẽ cập nhật. Việc xác nhận phiên bản cuối cùng giúp hạn chế nhầm lẫn khi triển khai lặp lại.', 'If insert positions or shapes need adjustment, record the changes on the sample or an updated drawing. Confirming the final version helps avoid confusion on repeat orders.'),
        ],
        figure: { image: '/images/factory.svg', alt: text('Minh họa hoạt động đóng gói tại nhà máy', 'Illustration of packaging work at a factory'), caption: text('Kiểm tra mẫu trong đúng quy trình thao tác dự kiến.', 'Review the sample in the intended workflow.') },
      },
      {
        id: 'thong-tin-can-chuan-bi', heading: text('Thông tin nên chuẩn bị khi yêu cầu tư vấn', 'Information to prepare for a consultation'),
        paragraphs: [
          text('Khi liên hệ tư vấn, bạn có thể gửi ảnh hoặc bản vẽ sản phẩm, thông tin về thùng đóng gói và số lượng dự kiến. Nếu chưa có bản vẽ khay, mẫu sản phẩm là điểm bắt đầu để trao đổi phương án.', 'For a consultation, share product photos or a drawing, carton details and estimated quantities. If you do not have a tray drawing, a product sample is a useful starting point.'),
          text('KDH Pack có thể tiếp nhận mẫu, trao đổi thiết kế lòng khay và làm mẫu thử theo thông tin được cung cấp. Quy cách và báo giá sẽ được xác nhận sau khi làm rõ yêu cầu.', 'KDH Pack can review a sample, discuss an insert layout and prepare a trial sample based on the information provided. Configuration and pricing are confirmed once the requirements are clear.'),
        ],
        bullets: [text('Ảnh, bản vẽ hoặc mẫu sản phẩm.', 'Product photos, a drawing or a physical sample.'), text('Kích thước thùng / kiện và cách xếp hàng dự kiến.', 'Carton or load dimensions and the intended packing arrangement.'), text('Số lượng dự kiến và yêu cầu đóng gói cần xác nhận.', 'Estimated quantities and any packaging requirements to confirm.')],
      },
    ],
  },
  {
    slug: 'khay-chong-tinh-dien-cho-linh-kien-dien-tu',
    category: text('GIẢI PHÁP NHÀ MÁY', 'MANUFACTURING SOLUTIONS'),
    title: text('Khay chống tĩnh điện cho linh kiện điện tử: khi nào cần?', 'Anti-Static Trays for Electronics: When Are They Needed?'),
    excerpt: text('Các câu hỏi cần làm rõ trước khi chọn khay cho quy trình xử lý linh kiện điện tử.', 'Questions to clarify before selecting a tray for an electronics handling process.'),
    publishedAt: '2026-12-08', readingMinutes: 4,
    image: '/images/factory.svg', imageAlt: text('Minh họa khu vực làm việc trong nhà máy', 'Illustration of a factory work area'),
    imageCaption: text('Yêu cầu cho khay cần được xác nhận cùng quy trình xử lý của nhà máy.', 'Tray requirements should be reviewed alongside the facility’s handling process.'),
    tags: [text('Khay định hình', 'Custom Trays'), text('Linh kiện điện tử', 'Electronic Components'), text('Yêu cầu đóng gói', 'Packaging Requirements')],
    introduction: text('Nếu quy trình của nhà máy có yêu cầu kiểm soát tĩnh điện, khay đóng gói cần được xem xét cùng yêu cầu nội bộ đó. Tên gọi “chống tĩnh điện” trên danh mục không thay thế cho tiêu chí, tài liệu hay phương pháp xác nhận mà khách hàng cần.', 'If a facility has electrostatic-control requirements, packaging trays should be reviewed against those internal requirements. An “anti-static” product label does not replace the criteria, documentation or verification method required by the customer.'),
    sections: [
      { id: 'lam-ro-yeu-cau', heading: text('Làm rõ yêu cầu từ quy trình nội bộ', 'Clarify internal process requirements'), paragraphs: [text('Trao đổi với bộ phận kỹ thuật hoặc chất lượng để biết yêu cầu nào áp dụng cho sản phẩm và công đoạn đóng gói. Làm rõ cách nhà máy nhận diện, lưu trữ và kiểm tra vật tư liên quan.', 'Ask the engineering or quality team which requirements apply to the product and packaging step. Clarify how the facility identifies, stores and checks the relevant materials.'), text('Nếu doanh nghiệp có tiêu chí nghiệm thu riêng, hãy gửi tiêu chí đó cho nhà cung cấp trước khi chốt phương án.', 'If the business has specific acceptance criteria, share them with the supplier before confirming an approach.')], bullets: [text('Loại linh kiện và cách xử lý trong quy trình.', 'The component type and how it is handled.'), text('Yêu cầu nội bộ cần đáp ứng.', 'Applicable internal requirements.'), text('Tài liệu cần có khi duyệt vật tư.', 'Documentation needed for material approval.')] },
      { id: 'chon-cau-hinh-khay', heading: text('Xác định cấu hình khay theo sản phẩm', 'Define the tray configuration around the product'), paragraphs: [text('Bố trí lòng khay vẫn cần dựa trên mẫu hoặc bản vẽ sản phẩm. Hãy thống nhất số lượng chi tiết, cách xếp vào khay và thao tác lấy hàng để phương án được xem xét trong đúng bối cảnh sử dụng.', 'The insert layout should still be based on a product sample or drawing. Agree on the number of components, how they are arranged and how they are removed so the proposal reflects actual use.'), text('Nếu có nhiều mã linh kiện hoặc nhiều phiên bản, nên liệt kê rõ từng mã cần đánh giá để tránh dùng nhầm mẫu tham chiếu.', 'If there are multiple component codes or versions, list each one to avoid reviewing the wrong reference sample.')], figure: { image: '/images/foam-tray.svg', alt: text('Khay minh họa với vị trí đặt linh kiện', 'Illustration of a tray arranged for components'), caption: text('Hình minh họa bố trí; khay thực tế cần thiết kế theo mẫu được cung cấp.', 'Layout illustration; the actual tray must be developed from the supplied sample.') } },
      { id: 'xac-nhan-mau', heading: text('Xác nhận mẫu và thông tin đi kèm', 'Confirm the sample and supporting information'), paragraphs: [text('Trước khi đặt hàng, xác nhận mẫu, mã hàng, phiên bản bản vẽ và yêu cầu tài liệu với các bên liên quan. Nếu cần thông tin kỹ thuật cụ thể, yêu cầu nhà cung cấp xác nhận bằng tài liệu; không suy đoán từ hình ảnh hoặc tên sản phẩm.', 'Before ordering, confirm the sample, item code, drawing version and documentation requirements with the relevant teams. Request written confirmation for specific technical information rather than inferring it from an image or product name.'), text('Lưu lại kết quả duyệt mẫu cùng quy cách đã thống nhất để làm căn cứ khi đặt hàng tiếp theo.', 'Keep the sample approval and agreed configuration as a reference for repeat orders.')], callout: { title: text('Không mặc định chứng nhận', 'Do not assume certification'), text: text('Chứng nhận, kết quả đo và khả năng đáp ứng một tiêu chuẩn cụ thể cần được nhà cung cấp xác nhận theo yêu cầu của khách hàng.', 'Any certification, test result or compliance with a specific standard must be confirmed by the supplier against customer requirements.') } },
    ],
  },
  {
    slug: 'nep-goc-giay-va-day-dai-giu-pallet-chac',
    category: text('KIẾN THỨC', 'PACKAGING INSIGHTS'),
    title: text('Nẹp góc giấy và dây đai: giữ pallet chắc khi vận chuyển', 'Paper Edge Protectors and Strapping for Secure Pallet Loads'),
    excerpt: text('Cách phối hợp nẹp góc và dây đai để bảo vệ cạnh thùng trong quá trình xếp pallet.', 'How to combine edge protectors and strapping when preparing cartons on a pallet.'),
    publishedAt: '2026-12-03', readingMinutes: 4,
    image: '/images/pallet-protection.svg', imageAlt: text('Minh họa kiện hàng được xếp trên pallet và cố định bằng dây đai', 'Illustration of cartons secured on a pallet with strapping'),
    imageCaption: text('Minh họa cách kết hợp nẹp góc và dây đai quanh kiện hàng.', 'Illustration of edge protectors and strapping around a load.'),
    tags: [text('Nẹp góc giấy', 'Paper Edge Protectors'), text('Dây đai', 'Strapping'), text('Pallet', 'Pallets')],
    introduction: text('Nẹp góc giấy và dây đai là hai vật tư có thể được dùng cùng nhau khi chuẩn bị kiện hàng trên pallet. Việc phối hợp cần căn cứ vào cách xếp thùng, yêu cầu vận chuyển và quy trình đóng gói thực tế của nhà máy.', 'Paper edge protectors and strapping can be used together when preparing pallet loads. Their arrangement should reflect carton stacking, shipping requirements and the facility’s actual packaging process.'),
    sections: [
      { id: 'kiem-tra-cach-xep', heading: text('Kiểm tra cách xếp thùng trên pallet', 'Review how cartons are stacked on the pallet'), paragraphs: [text('Trước tiên, xác định cách bố trí thùng và các cạnh dễ bị ảnh hưởng khi xếp chồng hoặc di chuyển. Cần kiểm tra pallet có phù hợp với kiện hàng và cách nâng chuyển dự kiến không.', 'First, review the carton arrangement and which edges may be affected during stacking or movement. Check that the pallet suits the load and intended handling method.'), text('Thông tin về kích thước kiện và cách xếp giúp nhà cung cấp tư vấn vật tư phù hợp hơn.', 'Load dimensions and stacking details help the supplier discuss suitable materials.') ] },
      { id: 'bo-tri-nep-goc', heading: text('Bố trí nẹp góc tại các cạnh cần bảo vệ', 'Place edge protectors along the edges to protect'), paragraphs: [text('Nẹp góc được đặt dọc theo cạnh thùng hoặc kiện theo phương án đóng gói đã thống nhất. Cần xem vị trí nẹp có ổn định trong lúc quấn hoặc siết đai và có phù hợp với kết cấu thùng không.', 'Place edge protectors along the carton or load edges according to the agreed packaging plan. Check that they stay in position during wrapping or strapping and suit the carton arrangement.'), text('Số lượng, vị trí và quy cách nẹp nên được xác nhận bằng mẫu đóng gói thực tế thay vì áp dụng chung cho mọi loại kiện.', 'Confirm the number, position and configuration using an actual packaging sample rather than applying one setup to every load.')], figure: { image: '/images/pallet-protection.svg', alt: text('Pallet hàng có nẹp góc và dây đai minh họa', 'Illustration of a pallet load with edge protectors and strapping'), caption: text('Vị trí vật tư cần được xác nhận trên cấu hình pallet thực tế.', 'Confirm material placement using the actual pallet configuration.') } },
      { id: 'kiem-tra-truoc-giao', heading: text('Kiểm tra kiện hàng trước khi giao', 'Check the load before dispatch'), paragraphs: [text('Sau khi đóng gói, kiểm tra dây đai và nẹp góc có nằm đúng vị trí, các thùng có xê dịch so với cách xếp ban đầu không, và kiện có thể được thao tác theo quy trình vận chuyển dự kiến không.', 'After packing, check that the straps and edge protectors are in the agreed positions, cartons have not shifted from the planned arrangement, and the load can be handled as intended.'), text('Nếu có thay đổi về loại thùng, cách xếp hoặc phương thức vận chuyển, hãy đánh giá lại cấu hình đóng gói cùng các bên liên quan.', 'If carton type, stacking or shipping method changes, review the packaging configuration with the relevant teams.')], bullets: [text('Ghi nhận quy cách pallet đã thống nhất.', 'Record the agreed pallet configuration.'), text('Kiểm tra mẫu đóng gói trước khi áp dụng lặp lại.', 'Review a packaging sample before repeating the process.'), text('Cập nhật phương án khi thay đổi kiện hoặc quy trình.', 'Revisit the plan when the load or process changes.')] },
    ],
  },
  {
    slug: 'checklist-thong-tin-khi-yeu-cau-khay-xop',
    category: text('HƯỚNG DẪN', 'GUIDE'),
    title: text('Checklist thông tin khi yêu cầu khay xốp định hình', 'What to Prepare When Requesting a Custom Foam Tray'),
    excerpt: text('Chuẩn bị mẫu, bản vẽ và thông tin đóng gói để buổi tư vấn khay diễn ra thuận lợi.', 'Prepare a sample, drawing and packaging details for a productive tray consultation.'),
    publishedAt: '2026-11-28', readingMinutes: 3,
    image: '/images/packaging-materials.svg', imageAlt: text('Minh họa vật tư đóng gói và kiện hàng', 'Illustration of packaging supplies and a shipping carton'),
    imageCaption: text('Thông tin đóng gói giúp xác định phạm vi tư vấn ban đầu.', 'Packaging details help define the initial consultation.'),
    tags: [text('Khay xốp định hình', 'Custom Foam Trays'), text('Yêu cầu báo giá', 'Quote Requests'), text('Nhà máy', 'Manufacturing')],
    introduction: text('Một yêu cầu rõ ràng giúp nhà cung cấp hiểu sản phẩm, quy trình và phạm vi cần tư vấn. Bạn không cần có sẵn bản vẽ khay; ảnh hoặc mẫu sản phẩm cùng thông tin đóng gói là điểm bắt đầu hữu ích.', 'A clear request helps the supplier understand the product, process and scope for consultation. You do not need a finished tray drawing; product photos or a sample, together with packaging details, are a useful starting point.'),
    sections: [
      { id: 'thong-tin-san-pham', heading: text('Thông tin sản phẩm', 'Product information'), paragraphs: [text('Chuẩn bị ảnh, bản vẽ hoặc mẫu sản phẩm sẽ đặt trong khay. Nếu có nhiều phiên bản, ghi rõ phiên bản nào cần được xem xét trước.', 'Prepare photos, a drawing or a sample of the product that will go in the tray. If there are several versions, identify which one to review first.'), text('Mô tả cách sản phẩm được đưa vào và lấy ra khỏi bao bì để làm rõ yêu cầu thao tác.', 'Describe how the product is placed into and removed from the packaging to clarify handling requirements.')], bullets: [text('Ảnh, bản vẽ hoặc mẫu sản phẩm.', 'Product photos, a drawing or a sample.'), text('Số lượng sản phẩm dự kiến trong mỗi bộ.', 'The expected number of products in each set.')] },
      { id: 'thong-tin-dong-goi', heading: text('Thông tin về thùng và quy trình đóng gói', 'Carton and packaging-process details'), paragraphs: [text('Chia sẻ kích thước thùng hoặc kiện, số lượng sản phẩm dự kiến trong mỗi thùng và cách đóng gói hiện tại. Những dữ liệu này hỗ trợ việc trao đổi bố trí lòng khay.', 'Share carton or load dimensions, the expected number of products per carton and the current packing method. These details support discussion of the tray layout.'), text('Nếu có các yêu cầu riêng của nhà máy, hãy ghi lại để xác nhận với bộ phận liên quan trước khi duyệt mẫu.', 'Record any facility-specific requirements and confirm them with the relevant team before approving a sample.')], bullets: [text('Kích thước thùng hoặc kiện.', 'Carton or load dimensions.'), text('Số lượng sản phẩm dự kiến.', 'Expected product quantity.'), text('Yêu cầu thao tác hoặc lưu kho cần trao đổi.', 'Handling or storage requirements to discuss.')] },
      { id: 'ke-hoach-so-luong', heading: text('Kế hoạch mẫu và số lượng', 'Sample and quantity planning'), paragraphs: [text('Cho biết số lượng dự kiến và nhu cầu làm mẫu nếu đã xác định. Nhà cung cấp có thể dựa trên thông tin này để trao đổi bước tiếp theo và chuẩn bị báo giá.', 'Share estimated quantities and whether a sample is needed, if known. The supplier can use this information to discuss next steps and prepare a quotation.'), text('Quy cách, vật liệu, số lượng tối thiểu và thời gian thực hiện cần được xác nhận trực tiếp theo từng yêu cầu.', 'Configuration, material, minimum quantities and lead times must be confirmed for each request.')], callout: { title: text('Thông tin liên hệ', 'Contact KDH Pack'), text: text('KDH Pack tiếp nhận mẫu, ảnh hoặc bản vẽ để trao đổi phương án khay và vật tư đóng gói.', 'KDH Pack can review samples, photos or drawings and discuss tray and packaging-supply options.') } },
    ],
  },
]

export const featuredArticles = articleCatalog.slice(0, 3)
