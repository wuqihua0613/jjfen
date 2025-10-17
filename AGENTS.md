# Repository Guidelines

## Project Structure & Module Organization
Backend Java code lives in `springboot/src/main/java/com/example/`, mirroring package names down to mapper XML in `springboot/src/main/resources/mapper/`. Shared YAML, SQL fixtures, and static assets stay under `springboot/src/main/resources/`; database DDL lives in `springboot/src/main/resources/sql/`. Backend tests belong in `springboot/src/test/java/com/example/`, aligning with production packages. The Vue 3 client resides in `vue/src/`, with manager views in `vue/src/views/manager/`, shared styles in `vue/src/assets/css/`, and sample artifacts in `files/FZScoreLite/`.

## Build, Test, and Development Commands
Run the API locally with `cd springboot && mvn clean spring-boot:run`, which starts the server on `http://localhost:9091`. Execute backend tests via `cd springboot && mvn test`. For the frontend, install dependencies once using `cd vue && npm install`, start development mode with `npm run dev`, and validate production behavior through `npm run build && npm run preview`.

## Coding Style & Naming Conventions
Java uses four-space indentation, PascalCase classes, and lowerCamelCase members. Inject Spring beans with `@Resource`, expose REST endpoints without hyphens (e.g., `/api/userProfile`), and always return the shared `Result` wrapper. SQL in MyBatis mappers stays uppercase while mapping snake_case columns to camelCase fields. Vue components follow PascalCase filenames, use `<script setup>`, and rely on default Prettier formatting.

## Testing Guidelines
Favor `@SpringBootTest` with `MockMvc` for controller coverage and transactional tests for services. Mapper specs should live beside fixtures under `springboot/src/test/java/`, covering pagination edges and null data paths (e.g., `shouldReturnEmptyPageForMissingCourse`). Document any manual frontend checks when automated tests are absent. Run `mvn test` and, when applicable, `npm run build` before submitting changes.

## Commit & Pull Request Guidelines
Craft imperative, Chinese-leaning commit summaries such as `feat: add course pagination`. Pull requests should state goals, link relevant issues, and note configuration or schema updates. Include UI screenshots for visual changes and list executed commands (e.g., `mvn test`, `npm run build`). When work crosses backend and frontend, tag reviewers from both domains to ensure full coverage.

## Security & Configuration Tips
Avoid editing `springboot/src/main/resources/application.yml`; prefer environment overrides (`DB_URL`, `DB_USERNAME`, `DB_PASSWORD`) or add `application-local.yml`. Update allowed origins via `springboot/src/main/java/com/example/common/CorsConfig.java` when exposing new clients. Store frontend secrets in `.env.local`, and ensure every `.env.*` declares `VITE_BASE_URL` pointing at the active backend.
