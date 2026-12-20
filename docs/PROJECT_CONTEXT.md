# KDH Pack Website Demo — Project Context

## 1. Project overview

KDH Pack is a bilingual corporate website demo for an industrial packaging supplier. The React frontend remains a static prototype using mock data and local-only interactions. A separate Java backend is now under development: Phases 1–4 are implemented, covering PostgreSQL/Flyway setup, admin session authentication, product/article category and content APIs, and quotation management. The frontend is not yet connected to the API.

The application uses React 19, TypeScript (strict mode), Vite, React Router, Tailwind CSS 3 and custom CSS. Important runtime dependencies are `react-i18next`/`i18next` for translations and `lucide-react` for icons. Tailwind is configured in `tailwind.config.js`; most page styling currently lives in `src/styles.css`.

The backend in `backend/` uses Java 21, Spring Boot 3.5.16, Maven, Spring Web, Spring Data JPA, Spring Security, Bean Validation, PostgreSQL, Flyway and springdoc OpenAPI. It uses server-side sessions and BCrypt for admin login. Product, article/category and quotation APIs are implemented; image upload/storage remains unimplemented.

Implemented screens include the homepage with product and article sections, dynamic product details, dynamic article details, and a not-found screen. There is no separate blog listing route and no admin interface.

## 2. Project structure

- `src/main.tsx` — browser entry point; initializes i18n, imports global CSS and mounts `App` inside `BrowserRouter` and React strict mode.
- `src/App.tsx` — public shell, route definitions, homepage sections, quotation form and route scroll manager.
- `src/components/SiteHeader.tsx` — shared top bar, language buttons, navigation and mobile menu.
- `src/components/SiteFooter.tsx` — shared company/contact footer.
- `src/components/FloatingContact.tsx` — globally rendered phone/contact, Facebook and Zalo actions.
- `src/pages/ProductDetailPage.tsx` — reusable product detail template selected by product slug.
- `src/pages/ArticleDetailPage.tsx` — reusable article detail template selected by article slug, including table of contents and related articles.
- `src/data/homepage.ts` — product groups and catalog cards shown on the homepage.
- `src/data/productDetails.ts` — longer product copy keyed by slug, with generic fallback content for products without unique detail copy.
- `src/data/articles.ts` — article catalog, including localized structured content, sections, figures, callouts and related-card source data.
- `src/i18n/` — i18next setup, localized content helper and JSON translations.
- `src/config/contact.ts` — social contact URL configuration. Both entries currently contain explicit replacement placeholders.
- `src/styles.css` — global visual system, page layouts, responsive rules and widget styling.
- `public/images/` — local SVG illustrations used as hero and product/article imagery.
- `docs/ui-template.pdf` — original visual reference document.
- `vite.config.ts` — Vite React plugin and network-access settings.
- `backend/pom.xml` — Spring Boot/Maven dependencies and Java target.
- `backend/src/main/java/com/kdhpack/backend/` — backend auth, catalog, common API/error, and configuration packages.
- `backend/src/main/java/com/kdhpack/backend/content/` — article and article-category entities, DTOs, repositories, mappers, services and controllers.
- `backend/src/main/resources/application*.yml` — backend defaults and development profile.
- `backend/src/main/resources/db/migration/` — PostgreSQL schema migrations V1–V4.
- `backend/src/test/java/` — authentication, product/category and article/category controller integration tests using H2.
- `backend/README.md` — backend startup, API, security, schema and phase documentation.
- `backend/docker-compose.yml`, `backend/.env.example` — local PostgreSQL setup and safe configuration template.

There is no separate shared layout component: `App` composes the shared header, route content, footer and floating widget around all defined public routes.

The backend is a separate Spring application rooted at `com.kdhpack.backend`. Feature packages use controller → service → repository/entity and DTO/mapper boundaries. JPA entities are not returned directly. Product and article controllers expose public read routes and admin management routes. `SecurityConfig` protects `/api/v1/admin/**` with `ROLE_ADMIN`, keeps public routes accessible, enables CORS for configured exact frontend origins, and uses CSRF for session-authenticated writes. `AdminBootstrapRunner` can create a local development admin from environment variables when the `dev` profile is enabled.

## 3. Architecture and implementation

### Entry point and routing

`src/main.tsx` imports `./i18n` before mounting the app. React Router uses `BrowserRouter`. `App.tsx` defines:

- `/` — homepage.
- `/san-pham/:slug` — product detail.
- `/kien-thuc/:slug` — article detail.
- `*` — not-found content.

`RouteScrollManager` scrolls to an element named by the route hash, or to the top when there is no hash. This supports homepage anchor links such as `/#quote`, `/#products` and `/#articles`, including navigation from detail pages. There are no admin routes or admin layout.

### Page composition and shared UI

The homepage sections (`Hero`, `About`, `Services`, `ProductSections`, `Process`, `Articles`, `QuoteForm`) are local components in `src/App.tsx`. The product and article detail pages are separate route components. `SiteHeader`, `SiteFooter` and `FloatingContact` are shared components rendered outside `Routes`, so they appear on the not-found screen and all current public pages.

### Mock data

Product groups and cards are in `src/data/homepage.ts`. User-visible product content is represented by `LocalizedText` (`{ vi: string; en: string }`), with stable slugs used in links. Product detail copy is separately keyed by slug in `src/data/productDetails.ts`; if no matching entry exists, the product page uses `generalProductCopy`. Product identity/category still comes from the homepage product catalog.

Articles are objects in `src/data/articles.ts`. An article has a stable slug and localized title, category, excerpt, tags, intro and structured sections. Sections can include paragraphs, bullets, subheadings, a figure and/or a callout. `featuredArticles` is the first three catalog entries and feeds the homepage article section; detail pages take up to three other catalog entries as related content.

The current image set is primarily locally authored SVG illustration placeholders, not a verified product photography library. `homepage.ts` assigns images through a cycling local illustration helper; its `_id` and `_width` arguments do not select remote photographs.

### Internationalization

`src/i18n/index.ts` registers `common`, `home`, `product`, `blog` and `contact` namespaces for Vietnamese and English. Vietnamese is the fallback/default. The initial language is read from localStorage key `kdh-pack-language`; language changes are written back to that key. `SiteHeader` buttons call `i18n.changeLanguage` without changing the current route. The i18n module also updates the document `lang`, title and meta description.

Static interface copy is in `src/i18n/locales/{vi,en}/*.json`. Product and article records carry their translations in TypeScript data and are selected with `localized()` from `src/i18n/localized.ts`. Avoid adding translated product/article prose directly to page components.

### Forms and interactions

The homepage quote form is client-only. It requires company, person, phone and product fields; it checks a basic phone character/length pattern and shows translated error or success feedback. A successful submission only changes local UI state; it does not send or save data. Product gallery thumbnails switch the displayed image. The article page builds its table of contents from section data and uses `IntersectionObserver` to mark the active section. Article sharing supports copying the current URL (Clipboard API) and opening an email compose link.

The header search icon is currently visual only and has no search interaction. The quote form includes a demo phone link, and the top bar/footer contain demo contact data (see Remaining work).

### Backend data and API

Backend schema is managed only through Flyway; Hibernate uses `ddl-auto: validate`. V1 creates `admin_users` and seeded product categories (`foam-trays`, `cargo-protection`, `packaging`). V2 creates `products` and ordered child tables for images, localized features and applications. Product/category text is stored as explicit Vietnamese/English columns; product slugs are stable and unique. Product image values currently store URL/alt-text metadata only; files are not uploaded or stored yet.

V3 creates `article_categories` (seeded with `kien-thuc` and `huong-dan`), `articles`, and ordered bilingual `article_tags`. Article title, summary and content are stored in Vietnamese/English columns; content is opaque text intended for editorial text/Markdown. The frontend mock article shape is richer and uses structured sections, figures and callouts, so the eventual frontend/API integration needs a content mapping decision.

V4 creates `quotations` with customer/company information, optional email/message, status, internal notes, archive state and timestamps. Quotation submission is public and does not require a session; management routes are admin-only.

The public API currently lists active product/article categories and published products/articles (only when their category is active), retrieves published products/articles by slug, and supports pagination, sorting, category filtering and case-insensitive prefix search. Admin APIs manage categories, products and articles, including drafts and publish state. Responses use `{ data: ... }`; errors use a consistent safe error object. Full endpoint and authentication details are in `backend/README.md`.

Public quotation submission accepts a validated request and stores it with status `NEW`. Admin routes list/page/filter by status, archive state and creation time; view detail; update status and internal notes; archive/unarchive; and delete. Public submission has an in-memory per-IP rate limit (default 5 requests per 10 minutes); it is instance-local and needs a shared limiter or gateway enforcement for scaled deployments.

## 4. Design system

The established palette is declared in `src/styles.css`:

- KDH blue: `--blue: #17478f`
- Navy: `--navy: #0b3476`
- Accent red: `--red: #ed1c2e`
- Ink: `#1d2e47`, muted text: `#617086`, pale background: `--mist: #edf2fa`

Typography uses Arial with Helvetica fallbacks. The design favors uppercase blue section headings, small letter-spaced eyebrow labels, red rules/accents, white cards, pale blue-gray section backgrounds and restrained shadows. The standard `.site-container` is capped at 1160px with responsive side gutters. Buttons use `.button`, `.button-blue` and `.button-red`.

Responsive breakpoints used by the stylesheet are 900px (tablet adjustments), 680px (mobile layouts) and 390px (small phone adjustments). Preserve the existing corporate blue/white style, typography and spacing when adding pages. Prefer the current CSS classes and components over introducing a new visual system or unnecessary dependencies.

The floating contact widget is desktop vertical and mobile horizontal. It uses `--blue` for phone, brand blue for Facebook/Zalo, and focus-visible outlines. Its stacking level is 15, below the sticky header (20).

## 5. Current routes

| Route | Current behavior |
|---|---|
| `/` | Homepage, including hero, company overview, product groups, process, featured articles and quote form. |
| `/san-pham/:slug` | Product detail for any item found in the homepage catalog; unmatched slugs show not-found content. |
| `/kien-thuc/:slug` | Article detail for a matching entry in `articleCatalog`; unmatched slugs show not-found content. |
| `*` | Shared not-found content with a link home. |

Backend routes use the `/api/v1` prefix. Implemented groups include `/admin/auth/**`, public/admin product categories and products, and public/admin article categories and articles. See the endpoint table in `backend/README.md` for methods and access requirements. OpenAPI JSON is served at `/api-docs` and Swagger UI at `/swagger-ui.html`.

Homepage hash destinations include `#about`, `#products`, category IDs (`#foam-trays`, `#cargo-protection`, `#packaging`), `#process`, `#articles` and `#quote`.

## 6. Completed work

- Responsive bilingual public homepage and reusable product/article detail templates.
- Product detail routing by stable slug, gallery controls, related products and quote links.
- Article detail routing by stable slug, structured article content, generated contents navigation, active-section tracking, related articles and sharing controls.
- Vietnamese/English language switching with route retention and localStorage persistence.
- Client-side quote-form validation and success/error feedback.
- Shared header/footer and globally rendered floating phone/Facebook/Zalo contact actions.
- Vite dev and preview servers configured to listen on all interfaces (`0.0.0.0`) and accept any host header (`allowedHosts: true`).
- Backend Phase 1: Maven/Spring Boot foundation, PostgreSQL/Flyway schema, common response/error handling, BCrypt admin login, session auth, CSRF, CORS and OpenAPI configuration.
- Backend Phase 2: bilingual product category CRUD and product CRUD; public active-category/published-product reads; pagination, sorting, prefix search, category/publication filters; validation, publication controls and category deletion guard.
- Backend Phase 3: bilingual article category CRUD and article CRUD/public reads; tags, content, SEO and publication metadata; pagination, sorting, prefix search, category/publication filters and category deletion guard.
- Backend Phase 4: public quotation submission and admin list/detail/status/notes/archive/delete; status/date/archive filters, request validation and configurable per-IP rate limiting.
- Backend controller integration tests for login/security, product/category and article/category CRUD, public visibility and filtering, running against H2. PostgreSQL migrations have not been executed in this environment.

## 7. Remaining work and limitations

- Replace demo contact data with verified company details. `common.json` contains placeholder phone/email/address/tax values; header/footer also hardcode `tel:02800000000` and `mailto:info@kdhpack.vn` in places. `src/config/contact.ts` has `REPLACE_WITH_COMPANY_PAGE` and `REPLACE_WITH_COMPANY_CONTACT` URL placeholders. The footer's Zalo text currently links to the quote section, not to Zalo.
- The backend does not yet implement image uploads/storage or frontend API integration. The frontend quote form remains local-only until wired to the public quotation API.
- There is no standalone article listing page; the current article listing is the homepage's featured article section.
- Header search button has no behavior. The frontend has no authentication or admin area; backend admin authentication exists separately for future content management.
- Only the EPE tray has detailed per-product copy; other catalog products use generic detail copy. The catalog is illustrative and technical data must be confirmed with the customer.
- Product and packaging visuals are local SVG illustrations/placeholders. Replace with approved customer imagery when available.
- The frontend has no automated test framework or test script; `npm run build` performs TypeScript project build/type-check and Vite production build. The backend has Maven integration tests; use `cd backend && mvn test` and `mvn verify` (Java 21 required).
- `vite.config.ts` intentionally accepts any Host header. Keep in mind this broad setting when running the development/preview server in untrusted network environments; local network reachability is enabled by binding to `0.0.0.0`.

## 8. Development instructions

```sh
npm install
npm run dev
npm run build
npm run preview
```

Backend development requires Java 21 and Docker Compose for PostgreSQL:

```sh
cd backend
cp .env.example .env
# Set local-only credentials in .env
docker compose up -d postgres
set -a && . ./.env && set +a
mvn spring-boot:run
```

Backend tests can run without Docker because the test profile uses H2 and disables Flyway: `cd backend && mvn test`. PostgreSQL migration compatibility should still be verified against PostgreSQL before deployment.

`npm run build` runs `tsc -b` and then `vite build`. The dev server defaults to Vite's port (normally 5173) and, due to `vite.config.ts`, is reachable on network interfaces. There is no `npm test` command.

Follow existing conventions: React function components, TypeScript, two-space indentation, translation JSON for interface copy, localized data records for product/article copy, stable slugs for routes, and shared design classes in `src/styles.css`. Keep mock content outside UI components. Update both `vi` and `en` translations when adding public-facing interface text. Do not present placeholder contact or technical details as verified company facts.

## 9. Important implementation details

- Product route matching first looks up the slug among `productGroups` in `homepage.ts`; `productDetails.ts` only adds detailed copy for selected products. A valid catalog slug still renders with generic detail copy if absent from that file.
- Detail-page internal links use React Router paths with hash anchors (for example `/#quote`). `RouteScrollManager` is responsible for hash scrolling after route changes.
- The phone action in `FloatingContact` is a link to `/#quote`, not a `tel:` call. The top bar phone and product detail quick-contact links remain separate phone links.
- Social URLs live only in `src/config/contact.ts` for the floating widget and are intentionally non-production placeholders.
- The stylesheet still contains earlier `.floating-contact` rules near the footer styles; the later `/* Floating contact actions */` rules override them and define the current three-action layout. If editing those styles, account for cascade order or consolidate the duplicated declarations.
- The Vite host configuration is development/preview server configuration, not a production hosting or deployment setup.
- Backend category/product APIs are not consumed by the frontend yet; frontend catalog and article data remain in TypeScript mock files.
- Local backend admin bootstrap only runs with the `dev` profile and configured `BOOTSTRAP_ADMIN_EMAIL` plus `BOOTSTRAP_ADMIN_PASSWORD`; do not use example credentials in shared environments. Session-authenticated state-changing browser requests need a CSRF token. Public quotation submission is CSRF-exempt by design because it is unauthenticated; it has a configurable in-memory rate limit which is per-instance.
- Product search is a case-insensitive prefix search across slug and Vietnamese/English product names, not a full-text or substring search.
- Product detail API image fields are URLs only. The Phase 5 storage abstraction and file validation are not implemented.

## 10. Next recommended task

Implement Phase 5: add replaceable local/S3-compatible image storage with file metadata, file type/size validation, and broader service/repository tests. Then plan frontend API integration, especially mapping structured mock article content to the current text content contract. Before deployment, run migrations against PostgreSQL and review session/CORS/bootstrap/rate-limit settings for the target environment.
