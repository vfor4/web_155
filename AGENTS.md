# Repository Guidelines

## Project Structure & Module Organization

The project is a React + TypeScript + Vite static frontend. Application code is in `src/`, with mock content in `src/data/`; static assets belong in `public/`.

## Build, Test, and Development Commands

Install dependencies with `npm install`. Run the local site with `npm run dev`, create a production build with `npm run build`, and preview it with `npm run preview`. No test framework is configured.

## Coding Style & Naming Conventions

Use TypeScript and React function components. Keep mock content separate from presentation, use descriptive component and data names, and follow the existing two-space indentation. Tailwind CSS is available alongside `src/styles.css` for the design system.

## Testing Guidelines

There is no test framework or test suite configured yet.

## Commit & Pull Request Guidelines

No Git history is available in this working directory, so project-specific commit conventions cannot yet be determined. Use concise, imperative commit subjects (for example, `Add account settings page`). Pull requests should explain the change, note relevant validation, link related issues when applicable, and include screenshots for user-facing visual changes.

## Security & Configuration

Do not commit credentials, tokens, or local environment files containing secrets. Document required configuration with a safe example file, such as `.env.example`, and keep real secrets in the appropriate local or managed environment.
