# Portfolio V2 — Development Reference

## Tech Stack

| Layer    | Technology                          |
|----------|-------------------------------------|
| Frontend | Vue 3 · Vite · Tailwind CSS v4      |
| Backend  | Spring Boot 3.4 · Java 21           |
| AI       | Spring AI 1.0 (Phase 4)             |
| Database | MySQL 8                             |
| Style    | Outfit · DM Sans · JetBrains Mono   |

---

## Project Structure

```
portfolio-v2/
├── front-end/          Vue 3 + Vite application
├── back-end/           Spring Boot application
├── .gitignore
└── DEVELOPMENT.md      ← this file
```

---

## Phase 1 — Spring Boot Skeleton ✅

**Goal:** Set up the backend project structure, connect to MySQL, expose the first API endpoint.

### Files Created

#### `back-end/pom.xml`
Maven project descriptor. Declares all dependencies and Java version.
- Spring Boot 3.4.4 parent (manages versions automatically)
- Spring Web — REST API support (`@RestController`, `@GetMapping` …)
- Spring Data JPA — ORM layer (`@Entity`, `@Repository` …)
- MySQL Connector/J — JDBC driver for MySQL 8
- Spring Validation — input validation annotations
- Lombok — removes boilerplate (`@Data`, `@Builder`, `@RequiredArgsConstructor` …)
- Spring AI BOM declared in `<dependencyManagement>`; actual AI starters are **commented out** until Phase 4

#### `src/main/.../PortfolioV2Application.java`
Spring Boot entry point. The `@SpringBootApplication` annotation enables auto-configuration and component scanning. Running `main()` starts the embedded Tomcat server on port 8080.

#### `src/main/.../config/CorsConfig.java`
Allows the Vue dev server (`localhost:5173`) to call our API without being blocked by browser CORS policy. Update `allowedOrigins` to the production domain before deploying.

#### `src/main/.../model/Project.java`
JPA entity mapped to the `projects` MySQL table.

| Column          | Type       | Purpose                                      |
|-----------------|------------|----------------------------------------------|
| `id`            | BIGINT PK  | Auto-incremented primary key                 |
| `num`           | VARCHAR    | Display label shown on frontend ("01", "02") |
| `title`         | VARCHAR    | Project title                                |
| `description`   | TEXT       | Full project description                     |
| `tags`          | TEXT       | Comma-separated tech tags ("Vue 3,MySQL")    |
| `link`          | VARCHAR    | Project URL                                  |
| `link_text`     | VARCHAR    | Button label ("View Project", "Visit Site")  |
| `external`      | BOOLEAN    | Opens link in new tab if true                |
| `image_url`     | VARCHAR    | Path/URL to screenshot (Phase 2)             |
| `display_order` | INT        | Controls sort order on frontend              |
| `created_at`    | DATETIME   | Set automatically on insert                  |

> `ddl-auto=update` means Spring will **create this table automatically** on first startup — no manual SQL needed.

#### `src/main/.../repository/ProjectRepository.java`
Interface extending `JpaRepository`. Spring generates all SQL at runtime — no implementation needed.
- `findAllByOrderByDisplayOrderAsc()` — fetch all rows sorted by `display_order`

#### `src/main/.../dto/ProjectDto.java`
Java record. Defines exactly what JSON shape the frontend receives. Separating this from the entity means database changes don't automatically break the API contract.

#### `src/main/.../service/ProjectService.java`
Business logic layer. Converts `Project` entities to `ProjectDto` objects:
- Splits the comma-separated `tags` string into `List<String>`
- Acts as the boundary between database representation and API representation

#### `src/main/.../controller/ProjectController.java`
HTTP handler. Maps `GET /api/projects` to `ProjectService.getAllProjects()` and returns `200 OK` with the JSON array.

#### `src/main/resources/application.properties`
Base configuration loaded in all environments.
- `spring.profiles.active=local` — activates `application-local.properties`
- `ddl-auto=update` — auto-creates/updates tables from entity classes
- Spring AI config lines commented out until Phase 4

#### `src/main/resources/application-local.properties`
Local-only database credentials. **Listed in `.gitignore` — never commit this file.**
Fill in your MySQL root password here.

#### `src/main/resources/sql/seed.sql`
Initial INSERT statements for the two existing projects. Run manually in MySQL Workbench after the first app startup (which creates the table).

### How to Start (Phase 1)

1. **Create the database** in MySQL Workbench:
   ```sql
   CREATE DATABASE portfolio_v2 CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
   ```

2. **Fill in your password** in `application-local.properties`:
   ```properties
   spring.datasource.password=YOUR_ACTUAL_PASSWORD
   ```

3. **Start the backend** from IntelliJ (run `PortfolioV2Application`) or terminal:
   ```bash
   cd back-end
   mvn spring-boot:run
   ```
   Spring will auto-create the `projects` table on first run.

4. **Seed initial data** — run `sql/seed.sql` in MySQL Workbench.

5. **Test the endpoint:**
   ```
   GET http://localhost:8080/api/projects
   ```
   Should return a JSON array with the two projects.

---

## Phase 2 — Projects Data from Database ✅

**Goal:** Replace hardcoded project data in the Vue frontend with data fetched from `GET /api/projects`.

### What Was Done

**`front-end/src/sections/ProjectsSection.vue`**
- Removed hardcoded `projects` array
- Added `axios` call to `GET /api/projects` inside `onMounted`
- Loading / error states rendered via `v-if` / `v-else-if`
- Response fields mapped to props expected by `ProjectCase.vue`
- Calls `reobserve()` after `nextTick` so dynamically rendered cards get scroll-reveal

**`front-end/src/composables/useScrollReveal.js`**
- Added `reobserve()` — re-queries and re-observes all `.reveal` elements; needed because IntersectionObserver only sees elements present at setup time

**`front-end/vite.config.js`**
- Added Vite dev proxy: `/api` → `http://localhost:8080` (avoids CORS during development)
- Added `vue({ template: { transformAssetUrls: false } })` — prevents Rollup from treating static `src` attributes as module imports (was causing build failure)

### ProjectCase.vue prop ↔ API field mapping

| Vue prop   | API field     |
|------------|---------------|
| `num`      | `num`         |
| `title`    | `title`       |
| `desc`     | `description` |
| `tags`     | `tags`        |
| `link`     | `link`        |
| `linkText` | `linkText`    |
| `external` | `external`    |

---

## Phase 3 — Admin Panel

**Goal:** Add/edit/delete projects from a password-protected UI without touching code or MySQL directly.

### Backend — New Files

#### `pom.xml` changes
Add two new dependency blocks:
- `spring-boot-starter-security` — Spring Security (authentication filter chain)
- `jjwt-api`, `jjwt-impl`, `jjwt-jackson` (io.jsonwebtoken 0.12.x) — JWT generation and validation

#### `config/SecurityConfig.java`
Spring Security filter chain configuration.
- `GET /api/projects` — public (portfolio visitors fetch project list)
- `POST /api/auth/login` — public (admin submits credentials to get a token)
- `DELETE /api/admin/**`, `POST /api/admin/**`, `PUT /api/admin/**` — require valid JWT
- CSRF disabled (stateless REST API; no browser sessions)

#### `util/JwtUtil.java`
JWT helper. Three methods:
- `generateToken(username)` — signs a token with a secret key (stored in `application-local.properties`), sets 24-hour expiry
- `validateToken(token)` — returns true if signature is valid and token is not expired
- `extractUsername(token)` — parses the subject claim

#### `filter/JwtAuthFilter.java`
`OncePerRequestFilter`. On every request:
1. Reads `Authorization: Bearer <token>` header
2. Validates the token via `JwtUtil`
3. Sets `SecurityContextHolder` so Spring Security treats the request as authenticated

#### `dto/LoginRequest.java`
Java record: `String username, String password`

#### `dto/AuthResponse.java`
Java record: `String token`

#### `dto/ProjectRequest.java`
Java record with all writable project fields (same as `Project` entity minus `id` and `createdAt`): `num`, `title`, `description`, `tags`, `link`, `linkText`, `external`, `imageUrl`, `displayOrder`

#### `controller/AuthController.java`
`POST /api/auth/login`
- Reads credentials from `application-local.properties` via `@Value`
- Compares submitted username/password
- Returns `AuthResponse` with signed JWT on match, `401` on mismatch

#### `service/AdminProjectService.java`
Business logic for admin mutations. Reuses the existing `ProjectRepository`.
- `createProject(ProjectRequest)` — maps request to entity, saves, returns new `ProjectDto`
- `updateProject(Long id, ProjectRequest)` — finds by id, updates fields, saves
- `deleteProject(Long id)` — finds by id, deletes

#### `controller/AdminProjectController.java`
Protected by the JWT filter.
- `POST    /api/admin/projects` → create
- `PUT     /api/admin/projects/{id}` → update
- `DELETE  /api/admin/projects/{id}` → delete

#### `application-local.properties` additions
```properties
admin.username=tom
admin.password=YOUR_ADMIN_PASSWORD
jwt.secret=YOUR_RANDOM_256_BIT_HEX_SECRET
```
Never commit this file (already gitignored).

---

### Frontend — New Files

#### `package.json`
Add `vue-router@4`.

#### `src/router/index.js`
Two routes:
- `/` → `PortfolioView.vue` (the public portfolio)
- `/admin` → `AdminView.vue` — navigation guard redirects to `/admin/login` if no token in localStorage

#### `src/views/PortfolioView.vue`
Thin wrapper that renders the current `App.vue` content (all sections + nav). `App.vue` becomes the router host.

#### `src/views/LoginView.vue`
Minimal login form (username + password). On submit:
1. `POST /api/auth/login`
2. Stores returned JWT in `localStorage`
3. Redirects to `/admin`

#### `src/views/AdminView.vue`
Admin dashboard shell. Header with "Admin" label and logout button. Contains `<AdminProjectTable />`.

#### `src/components/AdminProjectTable.vue`
Fetches all projects from `GET /api/projects`, renders them in a table. Each row has **Edit** and **Delete** buttons. Delete calls `DELETE /api/admin/projects/{id}` with the JWT header. Edit opens `<ProjectFormModal />` pre-filled.

#### `src/components/ProjectFormModal.vue`
Form with all project fields. Used for both create and edit:
- Create: `POST /api/admin/projects`
- Edit: `PUT /api/admin/projects/{id}`
Closes on success and refreshes the table.

#### `src/composables/useAuth.js`
- `login(token)` — saves token to localStorage
- `logout()` — clears token, redirects to `/admin/login`
- `isAuthenticated()` — returns true if valid token exists
- `getAuthHeader()` — returns `{ Authorization: 'Bearer <token>' }` for axios calls

#### `main.js`
Add `app.use(router)`.

---

### How to Test Phase 3

1. Start backend, `POST /api/auth/login` with correct credentials → receive JWT
2. `POST /api/admin/projects` with `Authorization: Bearer <token>` header → new row appears in DB
3. Navigate to `localhost:5173/admin` → login form; authenticate → project table
4. Add a project via the form → it appears on `localhost:5173/#projects` without touching any code

---

## Phase 4 — Spring AI Integration

**Goal:** Add a portfolio chatbot so visitors can ask questions about Tom's background, projects, and skills.

### Backend — Changes

#### `pom.xml`
Uncomment the Anthropic starter (consistent with this project already using Claude):
```xml
<dependency>
    <groupId>org.springframework.ai</groupId>
    <artifactId>spring-ai-anthropic-spring-boot-starter</artifactId>
</dependency>
```

#### `application-local.properties` addition
```properties
spring.ai.anthropic.api-key=sk-ant-...
```

#### `application.properties` addition
```properties
spring.ai.anthropic.chat.options.model=claude-haiku-4-5-20251001
```
Haiku: fast and inexpensive for a chat widget; upgrade to Sonnet if needed.

#### `config/AiConfig.java`
`@Bean ChatClient` pre-loaded with a system prompt:
> "You are a helpful assistant for Tom Cui's portfolio website. Answer questions about Tom's skills, work experience, and projects. Be concise and friendly."

#### `dto/ChatRequest.java`
Java record: `String message`

#### `dto/ChatResponse.java`
Java record: `String reply`

#### `service/AiChatService.java`
On each chat request:
1. Fetches all projects from `ProjectRepository` and formats them as a compact JSON summary
2. Prepends them to the user message as context (simple RAG — no vector DB needed at this scale)
3. Calls `ChatClient.prompt().user(contextualMessage).call().content()`
4. Returns the reply

The context block looks like:
```
[Portfolio Context]
Projects: [{"title":"Portfolio V2","tags":["Vue 3","Spring Boot"],...}, ...]

User question: What stack did Tom use for his portfolio?
```

#### `controller/AiController.java`
`POST /api/ai/chat` — public endpoint (no JWT required, visitors use it).
Accepts `ChatRequest`, delegates to `AiChatService`, returns `ChatResponse`.

`CorsConfig.java` — no changes needed (already allows all origins).

---

### Frontend — New File

#### `src/components/ChatWidget.vue`
Floating chat button in the bottom-right corner (fixed position). On click, expands to a chat panel:
- Message list (user messages right-aligned, assistant messages left-aligned)
- Text input + send button
- Sends `POST /api/ai/chat`, appends response to the list
- Loading indicator while waiting for response

#### `App.vue` change
Add `<ChatWidget />` as the last element (outside all sections, always visible on every page).

---

### How to Test Phase 4

1. Backend starts without error — Spring AI auto-configures the Claude client from the API key
2. `POST /api/ai/chat` with `{"message":"What projects has Tom built?"}` → natural-language reply referencing actual DB projects
3. Chat widget opens on the frontend, user types a question, response appears in the panel

---

## Quick Reference

| Command                        | Purpose                          |
|--------------------------------|----------------------------------|
| `cd front-end && npm run dev`  | Start Vue dev server (port 5173) |
| `cd back-end && mvn spring-boot:run` | Start Spring Boot (port 8080) |
| `GET /api/projects`            | List all projects                |
