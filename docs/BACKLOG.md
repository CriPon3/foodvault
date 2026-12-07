# FoodVault — Project Backlog

> A Java mentorship project building a food-themed ordering kiosk CLI application.
> Each phase introduces one architectural or design concept and applies it directly to the codebase.
> Legends: ✅ Done · 🔄 In Progress · 🔲 Planned

---

## Phase 1 — Clean Code + Domain Modeling ✅
**Concepts:** Meaningful naming · Small methods · Immutability · Java records · Guard clauses

| # | User Story | Status | Notes |
|---|-----------|--------|-------|
| 1.1 | Create `Unit` enum and `Ingredient` record | ✅ | Used Java record for immutability; compact constructor validates name and quantity |
| 1.2 | Create `RecipeCategory` enum and `Recipe` class | ✅ | Guard clause pattern applied; `List.copyOf()` for immutable ingredient view |
| 1.3 | Create `Menu` class with mutable recipe list | ✅ | `Collections.unmodifiableList()` for live read-only view; `equalsIgnoreCase` for removal |

**Key lessons learned:**
- `isBlank()` over `isEmpty()` for user-facing strings
- Guard clause pattern: throw early, then assign — never use `else` after a `throw`
- `List.copyOf()` (snapshot) vs `Collections.unmodifiableList()` (live view) serve different purposes
- Null checks must come before any method call on the variable

---

## Phase 2 — SOLID Principles + Service Layer ✅
**Concepts:** SRP · OCP · ISP · DIP · Repository pattern · Optional

| # | User Story | Status | Notes |
|---|-----------|--------|-------|
| 2.1 | Define `RecipeRepository` and `MenuRepository` interfaces | ✅ | Interfaces expose only what callers need; no implementation details |
| 2.2 | Implement `InMemoryRecipeRepository` and `InMemoryMenuRepository` | ✅ | `Map<LocalDate, Menu>` for O(1) date lookup; no-arg constructors own their storage |
| 2.3 | Implement `RecipeService` with TDD | ✅ | Constructor takes interface (DIP); `searchByName` uses partial case-insensitive matching |
| 2.4 | Implement `MenuService` and `NutritionCalculator` with TDD | ✅ | NutritionCalculator has zero repo deps (SRP); `double` precision throughout |
| 2.5 | Add `RecipeEventListener` observer + `RecipeAuditLog` | ✅ | Custom typed interface (not deprecated `java.util.Observer`); `LocalDateTime` timestamps |

**Key lessons learned:**
- `throws ExceptionType` is redundant for unchecked (runtime) exceptions
- Repositories own their backing store — callers must not inject a map they retain a reference to
- Silent failures (no-ops) are harder to debug than explicit exceptions
- `NullPointerException` vs `IllegalArgumentException` — choose the one that reflects intent

---

## Phase 3 — Design Patterns ✅
**Concepts:** Builder · Factory Method · Strategy · Observer

| # | User Story | Status | Notes |
|---|-----------|--------|-------|
| 3.1 | Implement `RecipeBuilder` with fluent API and validation | ✅ | `void validate()`; `IllegalStateException` for incomplete state; null-default fields |
| 3.2 | Implement `IngredientBuilder` | ✅ | Pattern transferred cleanly from `RecipeBuilder` with no prompting |
| 3.3 | Implement `RecipeFactory` + cuisine factories | ✅ | `@FunctionalInterface`; `RecipeFactoryProvider` uses switch expression; factories use builders internally |
| 3.4 | Implement sort strategies: `SortByName`, `SortByPrepTime`, `SortByCategory` | ✅ | Method references throughout; filter-before-sort in `listRecipes()` |
| 3.5 | Implement filter strategies: `FilterByCategory`, `FilterByMaxPrepTime` | ✅ | Inclusive boundary on time filter; student corrected test boundary independently |
| 3.6 | Implement display strategies: `CompactDisplay`, `DetailedDisplay` | ✅ | `Recipe.print()` deleted; presentation logic fully out of domain |

**Key lessons learned:**
- Builder: `void validate()` — a method that always throws or does nothing has no meaningful return value
- Factory: interface method names describe the *role*, not the *result* — `createSampleRecipe()` not `createFettuccineAlfredo()`
- Strategy: pure functions — same input, same output, no side effects; filter before sort for efficiency
- `@FunctionalInterface` enforces single-method contract at compile time; any such interface can be satisfied by a lambda

---

## Phase 4 — Layered Architecture ✅
**Concepts:** Presentation / Application / Domain / Infrastructure layers · Dependency rule · CLI as adapter

| # | User Story | Status | Notes |
|---|-----------|--------|-------|
| 4.1 | Restructure packages into four layers | ✅ | Package renamed `io.jeff` → `io.crisp`; dependency rule verified |
| 4.2 | Implement `ConsoleRouter` + `ConsoleCommandHandler` interface | ✅ | Dynamic dispatch via `stream().filter().findFirst().ifPresentOrElse()` |
| 4.3 | Implement command handlers: `AddRecipeCommand`, `ListRecipesCommand`, `ShowMenuCommand`, `HelpCommand` | ✅ | One class per command; all output via `ConsoleFormatter`; `try/catch` on all user input parsing |
| 4.4 | Refactor `Main` to pure composition root | ✅ | Only wiring; no logic; handlers list constructed in dependency order |

**Key lessons learned:**
- Composition root is the one class deliberately exempt from the dependency rule
- `@FunctionalInterface` + named `Predicate`/`Consumer`/`Runnable` variables make stream dispatch readable
- User input errors must be caught and formatted — never let them propagate as raw exceptions
- `ServiceImpl` suffix is a code smell; prefer `DefaultRecipeService` or drop the interface when there is only one implementation

---

## Phase 5 — Hexagonal Architecture 🔄
**Concepts:** Ports & adapters · Input ports (driving) · Output ports (driven) · Adapter swappability

| # | User Story | Status | Notes |
|---|-----------|--------|-------|
| 5.1 | Define input port interfaces: `ManageRecipesUseCase`, `ManageMenusUseCase` | ✅ | Merged old `RecipeService`/`MenuService` interfaces; concrete classes implement port.in directly |
| 5.2 | Implement `FileRecipeRepository` as a second output adapter | 🔲 | Swap in `Main` with zero changes to the core; validates port/adapter separation |

---

## Phase 6 — Testing 🔄
**Concepts:** Unit vs integration tests · Arrange-Act-Assert · Mockito · TDD red-green cycle

> Note: TDD introduced from Phase 2 — test classes grow alongside each phase.

| # | User Story | Status | Notes |
|---|-----------|--------|-------|
| 6.1 | `InMemoryRecipeRepositoryTest` | ✅ | 8 cases including edge cases (overwrite, case-insensitivity) |
| 6.2 | `RecipeServiceTest` | ✅ | 6 cases; uses real `InMemoryRecipeRepository` |
| 6.3 | `MenuServiceTest` | ✅ | 6 cases; validates service-level guards and cross-service lookup |
| 6.4 | `NutritionCalculatorTest` | ✅ | 4 cases; pure unit tests with no dependencies |
| 6.5 | `CommandHandlerTest` | ✅ | Tests all three command handlers via captured System.out |
| 6.6 | `RecipeServiceTest` with Mockito mocks | 🔲 | Replace real repo with mock; verify interactions not just state |
| 6.7 | `FileRecipeRepositoryTest` using `@TempDir` | 🔲 | Tests I/O without touching real filesystem |
| 6.8 | `LayerDependencyTest` with ArchUnit (optional) | 🔲 | Compiler-enforced layer rules as permanent guardrails |

---

## Phase 7 — Ordering Kiosk Feature ✅
**Concepts:** Aggregate root · Value objects · State machine · Domain-driven feature slices

> The application becomes an interactive ordering kiosk. A customer browses the menu,
> adds dishes to their order, and confirms or cancels it.

| # | User Story | Status | Notes |
|---|-----------|--------|-------|
| 7.1 | Add `price` field to `Recipe`; update `RecipeBuilder` | ✅ | Enables total calculation at checkout |
| 7.2 | Model `OrderStatus` enum, `OrderItem` record, `Order` aggregate | ✅ | `Order` owns its items; OPEN → CONFIRMED / CANCELLED; empty orders cannot be confirmed |
| 7.3 | Define `PlaceOrderUseCase` (port.in) + `OrderRepository` (port.out) | ✅ | `confirmOrder()`/`cancelOrder()` return the finalized order (captured before reset) |
| 7.4 | Implement `OrderService` + `InMemoryOrderRepository` | ✅ | One active order per session, reset after confirm/cancel |
| 7.5 | CLI commands: `order`, `view-order`, `checkout`, `cancel-order` + wiring in `Main` | ✅ | Multi-word dish names: last token = quantity |
| 7.6 | `OrderServiceTest` | ✅ | State transitions, empty-order guard, double-confirm |
| 7.7 | `browse [category]` via narrow `BrowseMenuUseCase` + `MenuItemDisplay` | ✅ | ISP: customer command can't reach admin methods; `list-recipes` removed from kiosk |
| 7.8 | `Money` value object (`BigDecimal` + `Currency`) replaces `double` | ✅ | Exact arithmetic; scale normalised in compact constructor; mixed currencies rejected |

**Key lessons learned:**
- A returned value carries the result — consume it (print the formatted string, capture the order before it's replaced)
- Type changes ripple past the compiler: format strings and `toString()` are only checked at runtime — smoke-test every command after a refactor
- Check, *then* use: a null guard placed after the first dereference never runs
- Never construct `BigDecimal` from a `double`

---

## Post-Mentorship Roadmap 🔲
| Step | Topic |
|------|-------|
| 🔲 | Convert to **Spring Boot REST API** — swap CLI adapter for HTTP; swap in-memory repos for Spring Data JPA |
| 🔲 | Add a real database (**PostgreSQL** + Hibernate) |
| 🔲 | Add **Spring Security** (JWT authentication) |
| 🔲 | **Docker** + deployment |
| 🔲 | Microservices / event-driven architecture |

---

*Last updated: Phase 5.1 complete — Phase 7 (kiosk feature) starting.*
