# Repository Guidelines

## Project Structure & Module Organization

The project contains a React + TypeScript + Vite frontend in the repository root and a Java + Spring Boot backend in `backend/`. Frontend mock content is in `src/data/`; static assets belong in `public/`. Backend code uses the `com.kdhpack.backend` package root and Maven layout (`backend/src/main/java`, `backend/src/main/resources`, `backend/src/test/java`).

## Build, Test, and Development Commands

Frontend: install dependencies with `npm install`; run `npm run dev`, build with `npm run build`, preview with `npm run preview`. Frontend has no test framework configured.

Backend: from `backend/`, run `docker compose up -d postgres`, source a local copy of `.env.example`, then use `mvn spring-boot:run`; run backend checks with `mvn test` and `mvn verify`. Requires Java 21 and Maven. Backend tests use H2; local development uses PostgreSQL.

## Coding Style & Naming Conventions

Frontend uses TypeScript/React function components and two-space indentation; keep mock content separate from presentation. Backend uses layered feature packages (controller/service/repository/entity/DTO/mapper/config), constructor injection, DTO validation and Flyway migrations; keep business logic out of controllers and never edit applied migration files. Tailwind CSS is available alongside `src/styles.css` for the frontend design system.

## Testing Guidelines

No frontend test framework is configured. Backend uses JUnit 5/Spring Boot Test with test sources under `backend/src/test/java`; run `mvn test` from `backend/`.

## Commit & Pull Request Guidelines

No Git history is available in this working directory, so project-specific commit conventions cannot yet be determined. Use concise, imperative commit subjects (for example, `Add account settings page`). Pull requests should explain the change, note relevant validation, link related issues when applicable, and include screenshots for user-facing visual changes.

## Security & Configuration

Do not commit credentials, tokens, or local environment files containing secrets. Document required configuration with a safe example file, such as `.env.example`, and keep real secrets in the appropriate local or managed environment.
