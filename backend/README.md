# KDH Pack Backend

Spring Boot API foundation for the KDH Pack React website. **Phases 1–4 are implemented**: PostgreSQL/Flyway setup, admin session authentication, bilingual product/article APIs, and public quotation submission with admin request management. Image upload/storage remains planned.

## Stack and structure

- Java 21, Spring Boot 3.5.16, Maven
- Spring Web, Spring Data JPA, Spring Security and Bean Validation
- PostgreSQL with Flyway-managed schema (`ddl-auto: validate`)
- springdoc OpenAPI / Swagger UI
- Package root: `com.kdhpack.backend`

```text
src/main/java/com/kdhpack/backend/
  auth/         admin account, principal, repository, service, auth controller, DTOs
  catalog/
    category/   bilingual product-category entity, CRUD service/controller/DTOs
    product/    product entity, localized collections, search, CRUD service/controller/DTOs
  content/
    category/   article category CRUD and ordering
    article/    bilingual article content, tags, search and publication management
  quotation/    public submissions and admin lifecycle/filtering
  common/       shared API response and exception handling
  config/       security, CORS, OpenAPI, bootstrap and CSRF configuration
src/main/resources/
  application.yml
  application-dev.yml
  db/migration/
```

Feature packages should keep controllers thin and put business logic in services. DTOs are API contracts; do not serialize JPA entities directly. Schema changes must be added as new Flyway migrations. Lombok is intentionally omitted because the Phase 1 classes remain readable without it.

## Run locally

Prerequisites: Java 21 and Docker Compose.

```sh
cd backend
cp .env.example .env
# Change both local example passwords in .env before starting.
docker compose up -d postgres
set -a
. ./.env
set +a
mvn spring-boot:run
```

The `dev` profile enables bootstrap-admin creation. It is idempotent by email and creates an account only when both `BOOTSTRAP_ADMIN_EMAIL` and `BOOTSTRAP_ADMIN_PASSWORD` are present. The password is stored as BCrypt, never as plaintext. Do not use the example credentials outside local development.

```sh
mvn test
mvn verify
```

`application.yml` supports environment overrides for the database URL/credentials, port, CORS origins, session timeout and secure-cookie flag. For an HTTPS deployment set `SESSION_COOKIE_SECURE=true`, provide production secrets through the deployment secret store, and disable development bootstrap after provisioning an admin account.

PostgreSQL is exposed on port 5432 by default. Docker data lives in the named volume `kdhpack-postgres-data`.

## Database schema

Flyway migrations create:

- `admin_users`: UUID key, case-insensitive unique email index, BCrypt hash, display name, ADMIN role, enabled state and UTC-capable timestamps.
- `product_categories`: UUID key, Vietnamese/English names and descriptions, unique stable slug, display order, active state and timestamps.
- `products`: UUID key and category FK, stable unique slug, localized names/descriptions/SEO fields, featured image URL, publication state and timestamps.
- `product_images`, `product_features`, `product_applications`: ordered relational collections with Vietnamese and English labels/copy. Images are URL metadata only; file upload/storage comes in a later phase.
- `article_categories`: bilingual names/descriptions, unique slug, active state, display order and timestamps. Seed categories are `kien-thuc` and `huong-dan`.
- `articles`: bilingual title, summary and content, category FK, featured image URL, author, SEO fields, publication state/date and timestamps.
- `article_tags`: ordered bilingual tags related to each article.
- `quotations`: customer and company contact details, product/service interest, request message, lifecycle status, internal notes, archive flag and timestamps.

The initial category rows mirror `src/data/homepage.ts`: `foam-trays`, `cargo-protection` and `packaging`. Keep schema changes in new Flyway migrations; do not edit an already-applied migration.

## Implemented API endpoints

All routes use `/api/v1`. Responses use `{ "data": ... }`; errors contain timestamp, HTTP status, code, safe message, request path and field violations.

| Method | Path | Access | Purpose |
|---|---|---|---|
| `GET` | `/api/v1/admin/auth/csrf` | Public | Creates/returns a CSRF token for browser clients. |
| `POST` | `/api/v1/admin/auth/login` | Public + CSRF | Validates admin credentials, rotates the session ID and starts an authenticated session. |
| `GET` | `/api/v1/admin/auth/me` | ADMIN session | Returns the current admin's ID, email, display name and role. |
| `POST` | `/api/v1/admin/auth/logout` | ADMIN session + CSRF | Invalidates the current session. |
| `GET` | `/api/v1/public/categories` | Public | Lists active product categories in display order. |
| `GET` | `/api/v1/public/products` | Public | Lists published products; supports `page`, `size`, `search`, `category`, `sortBy`, `direction`. |
| `GET` | `/api/v1/public/products/{slug}` | Public | Gets a published product by slug. |
| `GET` | `/api/v1/admin/categories` and `/{id}` | ADMIN session | Lists or gets product categories. |
| `POST` / `PUT` / `DELETE` | `/api/v1/admin/categories[/{id}]` | ADMIN session + CSRF for writes | Creates, updates or deletes a category. Deletion is rejected while products reference it. |
| `GET` | `/api/v1/admin/products` | ADMIN session | Paginated product list with search, category and publication filters. |
| `GET` | `/api/v1/admin/products/{id}` or `/slug/{slug}` | ADMIN session | Gets a product by UUID or slug, including drafts. |
| `POST` / `PUT` / `DELETE` | `/api/v1/admin/products[/{id}]` | ADMIN session + CSRF for writes | Creates, updates or deletes products. |
| `PATCH` | `/api/v1/admin/products/{id}/publication` | ADMIN session + CSRF | Publishes or unpublishes a product. |
| `GET` | `/api/v1/public/article-categories` | Public | Lists active article categories in display order. |
| `GET` | `/api/v1/admin/article-categories` and `/{id}` | ADMIN session | Lists or gets article categories. |
| `POST` / `PUT` / `DELETE` | `/api/v1/admin/article-categories[/{id}]` | ADMIN session + CSRF for writes | Creates, updates or deletes article categories. Deletion is rejected while articles reference it. |
| `GET` | `/api/v1/public/articles` | Public | Lists published articles; supports `page`, `size`, `search`, `category`, `sortBy`, `direction`. |
| `GET` | `/api/v1/public/articles/{slug}` | Public | Gets a published article by slug. |
| `GET` | `/api/v1/admin/articles` | ADMIN session | Paginated article list with search, category and publication filters. |
| `GET` | `/api/v1/admin/articles/{id}` or `/slug/{slug}` | ADMIN session | Gets an article by UUID or slug, including drafts. |
| `POST` / `PUT` / `DELETE` | `/api/v1/admin/articles[/{id}]` | ADMIN session + CSRF for writes | Creates, updates or deletes articles. |
| `PATCH` | `/api/v1/admin/articles/{id}/publication` | ADMIN session + CSRF | Publishes or unpublishes an article. |
| `POST` | `/api/v1/public/quotations` | Public | Validates and accepts a quote request without authentication; returns only the receipt ID, status and creation time. Email and message are optional; customer, company, phone and interest are required. |
| `GET` | `/api/v1/admin/quotations` | ADMIN session | Paginated list; filters by `status`, `archived`, `createdFrom`, `createdTo`. Supports sorting by `createdAt`, `updatedAt`, `customerName`, `companyName`, or `status`. |
| `GET` | `/api/v1/admin/quotations/{id}` | ADMIN session | Returns full request details and internal notes. |
| `PATCH` | `/api/v1/admin/quotations/{id}/status` | ADMIN session + CSRF | Changes status (`NEW`, `CONTACTED`, `PROCESSING`, `COMPLETED`, `CANCELLED`). |
| `PATCH` | `/api/v1/admin/quotations/{id}/notes` | ADMIN session + CSRF | Adds or clears private internal notes. |
| `PATCH` | `/api/v1/admin/quotations/{id}/archive` | ADMIN session + CSRF | Archives or restores a request. |
| `DELETE` | `/api/v1/admin/quotations/{id}` | ADMIN session + CSRF | Permanently deletes a request. |

Pagination defaults to page `0`, size `12` (maximum `100`). Product sort fields: `createdAt`, `updatedAt`, `nameVi`, `nameEn`, `slug`; article sort fields: `createdAt`, `updatedAt`, `publishedAt`, `titleVi`, `titleEn`, `slug`. Direction is `ASC` or `DESC`. Product/article search is a case-insensitive prefix match on slug and localized names/titles.

Article `contentVi` and `contentEn` fields currently carry editorial text (for example Markdown); the API treats this content as opaque text. Tags are stored as ordered Vietnamese/English pairs. The first publication sets `publishedAt` when no date is provided; admins may also supply a publication date.

Quotation listing defaults to non-archived requests. Supply `archived=true` to see archived requests. `createdFrom` and `createdTo` accept ISO-8601 instants; reversed ranges return a validation error. Public quote submission is exempt from CSRF because it does not use an authenticated browser session. A configurable in-memory IP window permits 5 submissions per 600 seconds by default (`QUOTATION_RATE_LIMIT_MAX_REQUESTS`, `QUOTATION_RATE_LIMIT_WINDOW_SECONDS`). This limiter is per application instance; deployments behind a proxy should configure trusted client-IP handling, and multi-instance deployments should move rate-limit state to a shared store or edge gateway.

OpenAPI JSON is at `/api-docs`; Swagger UI is at `/swagger-ui.html`. The current spec only describes implemented controller operations; future feature endpoints should be documented as each phase is added.

## Authentication flow

This foundation uses server-side HTTP sessions rather than browser-stored bearer tokens. Admin login is email/password over HTTPS in production; passwords use BCrypt (work factor 12). Successful login rotates the session ID. Session cookies are HttpOnly and SameSite=Lax; HTTPS deployments must set the secure-cookie flag. Only `ROLE_ADMIN` currently exists and all `/api/v1/admin/**` APIs require it.

The React admin client will be a separate origin during development, so CORS allows only configured exact origins and credentials. Browser flow:

1. `GET /api/v1/admin/auth/csrf` with `credentials: 'include'`; retain the returned token and session cookie.
2. `POST /api/v1/admin/auth/login` with JSON, credentials included and `X-CSRF-TOKEN` header.
3. Keep the session cookie in the browser; call `/me` for the authenticated identity.
4. Send the returned CSRF token in `X-CSRF-TOKEN` with every state-changing request, including logout; call logout to invalidate the session.

Sessions are simple to revoke and keep credentials out of localStorage, but they require session storage and browser cookie/CSRF handling. For a future cross-domain deployment, configure trusted origins and cookie attributes deliberately; do not replace CSRF protection with wildcard CORS. Admin login rate limiting remains future security work.

## Planned phases

1. Foundation: project setup, schema baseline, common errors, admin session authentication.
2. Products and product categories: CRUD, published public reads, search/filter/pagination.
3. **Articles and article categories (implemented):** CRUD, published public reads, bilingual tags/content, search/filter/pagination.
4. **Quotations (implemented):** validated public submission, admin status/notes/archive management, filtering and basic per-IP abuse controls.
5. Image storage abstraction, broader service/repository tests, and final integration documentation.

The React app still reads product/article content from TypeScript mock data and the quote form only updates client-side state. Frontend API integration is intentionally deferred until the backend feature set is ready.
