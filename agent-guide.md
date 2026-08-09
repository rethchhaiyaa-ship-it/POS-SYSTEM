# Agent Guide — POS_Sys

Guide for AI agents (and new developers) to understand this project quickly and avoid making assumptions that contradict its actual state.

## What this project is

A **Point of Sale (POS) backend** built with **Spring Boot 3.5.5 / Java 21** plus a **framework-less frontend** (plain HTML + CSS + vanilla JS). It manages users, cashiers, product categories, products, dining tables, and orders. It is a work-in-progress: `ProductController` is still a stub (hardcoded data, no DB), and the frontend may call URLs that do not match the backend routes (see "Known inconsistencies").

## Tech stack

| Concern | Choice |
|---|---|
| Backend | Spring Boot 3.5.5 (`spring-boot-starter-parent`) |
| Language | Java 21 |
| Persistence | **Spring Data JPA / Hibernate only** (all current controllers go through JPA services; JdbcTemplate no longer used) |
| Database | MySQL (`mysql-connector-j`) |
| Validation | `spring-boot-starter-validation` (Bean Validation) |
| API docs | `springdoc-openapi-starter-webmvc-ui` (Swagger UI) |
| Boilerplate | Lombok (`@Data` etc.) |
| Frontend | Vanilla HTML/CSS/JS, served separately via VS Code Live Server (ports 5500/5501) |
| Build | Maven wrapper (`./mvnw`) |

## Project layout

```
POS_Sys/
├── index.html / index.css / index.js      # Cashier CRUD page (frontend)
├── Category.html / Category.css / category.js  # Category CRUD page (frontend)
├── pom.xml
├── mvnw / mvnw.cmd
├── agent-guide.md                         # this file
├── .env                                   # DB creds (gitignored; NOT auto-loaded)
└── src/
    ├── main/java/com/example/POS_Sys/
    │   ├── PosSysApplication.java         # entry point
    │   ├── config/Webconfigure.java       # CORS config
    │   ├── controller/                    # REST endpoints, delegate to services
    │   ├── service/                       # *Service classes (CRUD + mapping orchestration)
    │   ├── mappers/                       # *Mapper classes (DTO <-> Entity)
    │   ├── dtos/<domain>/                 # per-domain request/response DTOs
    │   │   ├── products/                  # ProductRequestDTO, ProductResponeDTO
    │   │   ├── orders/                    # OrderRequestDTO, OrderResponeDTO
    │   │   ├── tables/                    # TableRequestDTO, TableResponeDTO
    │   │   ├── cashiers/                  # CashierRequestDTO, CashierResponeDTO
    │   │   ├── categories/                # CategoryRequestDTO, CategoryResponeDTO
    │   │   └── users/                     # UserRequestDTO, UserResponeDTO
    │   ├── models/                        # JPA entities (Cashier, Category, Order, Product, Table, User)
    │   ├── repositories/                  # Spring Data JPA repos (one per entity)
    │   └── enums/                         # TableStatus, OrderStatus, UserRole
    └── main/resources/application.properties
    └── test/java/.../PosSysApplicationTests.java  # context-load test only
```

## Backend architecture

- **Service layer is now the norm.** Each domain has: `Entity` → `*Repository` (JpaRepository) → `*Service` (CRUD, throws `EntityNotFoundException`) → `*Controller` (thin, returns `Map` responses). Mappers convert DTOs to/from entities.
- **Mapper pattern:**
  - `toEntity(dto)` builds the entity, resolving `@ManyToOne` references via the injected repository (`resolveXxx(id)` helper + `EntityNotFoundException` if missing). See `ProductMapper`, `OrderMapper`.
  - `toResponse(entity)` flattens lazy relations into plain response DTOs (e.g. `OrderResponeDTO` includes `tableName`/`cashierName`).
- **Response shape** (consistent now):
  - Reads: `Map.of("status", "success", "data", <list|object>)`.
  - Writes: `Map.of("message", "...", "data", <created/updated object>)`.
  - Deletes: `Map.of("message", "...")`.
- **DTO naming convention:** request DTOs are `*RequestDTO`; response DTOs are **`*ResponeDTO`** (this "Respone" spelling is intentional/misspelled throughout — keep it).
- **Validation:** `@Valid @RequestBody` on write endpoints; `jakarta.validation` annotations (`@NotBlank`, `@NotNull`, `@Size`, `@Email`, `@DecimalMin`, `@Digits`) on DTOs and entities.
- **Lazy relations:** entities use `FetchType.LAZY` with `@ToString.Exclude` / `@EqualsAndHashCode.Exclude`. Access lazy fields inside a transactional boundary; services are `@Service` (not `@Transactional`) — beware `LazyInitializationException` in `toResponse` if you call it outside a session.
- **CORS** (`Webconfigure`): only allows `http://127.0.0.1:5500`, `:5501`, `localhost:5500/5501`. Add origins here if you need more.

## API endpoints (as coded)

| Method | Path | Controller | Notes |
|---|---|---|---|
| GET/POST/PUT/DELETE | `/cashier` (+ `/{id}`) | CashierController | JPA-backed, body `{cashier_name, cashier_phone, cashier_username}` |
| GET/POST/PUT/DELETE | `/api/category` (+ `/{id}`) | CategoryController | JPA-backed, body `{category_name}` |
| GET/POST/PUT/DELETE | `/table` (+ `/{id}`) | TableController | JPA-backed, body `{tablename, status}` |
| GET/POST/PUT/DELETE | `/order` (+ `/{id}`) | OrderController | JPA-backed, body `{tableId, cashierId}` |
| GET/POST/PUT/DELETE | `/user` (+ `/{id}`) | UserController | JPA-backed, body `{email, password, role}` |
| GET/POST/PUT/DELETE | `/product` | ProductController | **stub** — hardcoded data, no DB |

Swagger UI is available at `/swagger-ui.html` (springdoc).

## Configuration / running

- `application.properties`:
  - DB URL: `jdbc:mysql://${DB_HOST:localhost}:${DB_PORT:3308}/${DB_NAME:POS_DB}`
  - user `root` / password `rootpass`
  - `spring.jpa.hibernate.ddl-auto=update` — **Hibernate creates/updates tables on startup** (existing `tb_*` tables are synced to entities). The MySQL schema/database must still exist; tables are auto-created.
- `application.properties` reads env vars `DB_HOST`/`DB_PORT`/`DB_NAME`; the `.env` file sets these (host `127.0.0.1`, port `3308`) but the app does not load `.env` itself — export the vars or rely on the defaults. MySQL must be running and reachable on that port, or startup fails with `JDBCConnectionException`.
- Run backend: `./mvnw spring-boot:run` (or `mvnw.cmd` on Windows). Default port `8080`.
- Run frontend: open `index.html` / `Category.html` via **Live Server** on port 5500/5501 (fetch calls target `http://localhost:8080` directly).

## Known inconsistencies / traps (do NOT "fix" silently)

1. **Frontend vs backend routes**: `index.js` calls `/cashier`, `category.js` calls `/category`, but the backend serves `/cashier` (was `/cashier/cashier`, now cleaned up) and `/api/category`. The frontend category page will NOT match the backend route.
2. **Cashier entity vs legacy DB**: entity fields `cashier_name/cashier_phone/cashier_username` and `id`; the pre-existing DB table used columns `fullname/phone/username/cashier_id`. With `ddl-auto=update`, Hibernate syncs the table to the entity (new columns), but old data may not line up. This is in-flux.
3. **`Table` model**: `@Id` field `tableId` maps to column `table_id`; fields are `tablename` (not `table_name`) and `status` (`TableStatus` enum: `AVAILABLE`/`OCCUPIED`). `Order` references `Table`.
4. **`Product` is unfinished**: `models/Product.java`, DTOs, `ProductMapper`, and `ProductRepository` exist, but `ProductController` still returns hardcoded data (stub). No `ProductService` yet.
5. **`Order` has no line items**: the order stores `table`/`cashier`/`status`/`orderDate`/`totalAmount` but there is no `OrderItem` entity/relation yet.
6. **No security/auth anywhere** — `User` is a plain entity; passwords are stored in plaintext. No Spring Security dependency.
7. **DTO spelling**: response DTOs are named `*ResponeDTO` (typo) consistently — do not "fix".
8. **Frontend style**: `var`/`let`, string concatenation, emoji icons, and `innerHTML`-based rendering in `index.js`; keep this style when editing.
9. There are typo'd code snippets (e.g. `"message :"` keys in older files, commented-out debug `System.out`). Leave them unless asked to clean up.

## Conventions to follow when editing

- **Always follow the layered pattern**: Controller → Service → (Mapper + Repository). Constructor-inject dependencies (`final` fields + explicit constructor; no `@Autowired` field injection).
- For new JPA entities: `@Data` + `@Entity` + `@jakarta.persistence.Table(name = "tb_...")`, IDENTITY generation, `jakarta.validation` constraints, `@Enumerated(EnumType.STRING)` for enums, `@ToString.Exclude`/`@EqualsAndHashCode.Exclude` on lazy associations.
- For new DTOs: put them in `dtos/<domain>/`, use `@Data`, add validation on request DTOs, keep the `*ResponeDTO` spelling for responses.
- For new mappers: `@Component`, `toEntity(dto)` + `toResponse(entity)`, `resolveXxx(id)` helpers for associations throwing `EntityNotFoundException`.
- For new services: `@Service`, CRUD methods (`getAll`, `getOne`, `create`, `update`, `delete`), duplicate checks where relevant, `EntityNotFoundException` for missing records.
- For new controllers: `@RestController` + `@RequestMapping("/<domain>")`, `@Tag` for Swagger, return `Map<String, Object>` responses, use `@Valid @RequestBody`.
- Entity package `com.example.POS_Sys.models`, controllers in `.controller`, repos in `.repositories`, services in `.service`, mappers in `.mappers`, DTOs in `.dtos.<domain>`, enums in `.enums`.
- Backend is CORS-restricted; new frontend origins must be added in `config/Webconfigure.java`.
- There are no meaningful tests (only `contextLoads`). If you add logic, add tests using the existing `spring-boot-starter-test` setup.

## Verification commands

- Build: `./mvnw.cmd clean package` (Windows) / `./mvnw clean package`
- Run: `./mvnw.cmd spring-boot:run`
- Tests: `./mvnw.cmd test` (currently only a context-load test; needs a running MySQL to pass)
