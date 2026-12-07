# FoodVault — Architecture

## Layered Architecture (Phase 4)

Each layer has one responsibility. The golden rule: **dependencies only point inward**.
An inner layer never imports from an outer layer.

```
┌─────────────────────────────────────────────────────────────┐
│                      PRESENTATION                           │
│          io.crisp.presentation / .presentation.command      │
│                                                             │
│   ConsoleRouter · ConsoleFormatter · Command Handlers       │
│                                                             │
│   Responsibility: translate user input into use-case calls  │
│   Knows about: application.port.in (input ports only)       │
└───────────────────────────┬─────────────────────────────────┘
                            │ calls
┌───────────────────────────▼─────────────────────────────────┐
│                      APPLICATION                            │
│    io.crisp.application · .port.in · .port.out              │
│                                                             │
│   RecipeService · MenuService · NutritionCalculator         │
│   ── port.in ──  ManageRecipesUseCase · ManageMenusUseCase  │
│   ── port.out ── RecipeRepository · MenuRepository          │
│                  EventPublisher                             │
│                                                             │
│   Responsibility: orchestrate business logic                │
│   Knows about: domain, port interfaces only                 │
└────────────┬──────────────────────────┬─────────────────────┘
             │ uses domain              │ calls via port.out
┌────────────▼────────────┐  ┌──────────▼──────────────────────┐
│         DOMAIN          │  │        INFRASTRUCTURE           │
│      io.crisp.domain    │  │     io.crisp.infrastructure     │
│      io.crisp.domain    │  │    .persistence · .logging      │
│         .builder        │  │                                 │
│                         │  │  InMemoryRecipeRepository       │
│  Recipe · Menu          │  │  InMemoryMenuRepository         │
│  Ingredient · Unit      │  │  FileRecipeRepository (Ph. 5)   │
│  RecipeCategory         │  │  ConsoleAuditLog                │
│  RecipeBuilder          │  │                                 │
│  IngredientBuilder      │  │  Responsibility: implement the  │
│                         │  │  port.out interfaces            │
│  Responsibility:        │  │  Knows about: domain + port.out │
│  model the world        │  └─────────────────────────────────┘
│  Knows about: nothing   │
└─────────────────────────┘

  ┌─────────────────────────────────────────────────────────┐
  │  CROSS-CUTTING  (no layer — available everywhere)       │
  │  io.crisp.factory · io.crisp.strategy                   │
  └─────────────────────────────────────────────────────────┘
```

---

## Hexagonal Architecture (Phase 5)

Also called **Ports & Adapters**. The application core is isolated from the outside world by ports.
Adapters plug into ports — swap an adapter, and the core never changes.

```
                    ┌─────────────────────────────┐
     CLI            │                             │        File System
  (driving)         │       APPLICATION CORE      │         (driven)
                    │                             │
  Presentation ───► │  port.in  ──►  Services     │ ──►  port.out  ───► FileRecipeRepository
  Layer        ───► │                             │                ───► InMemoryRecipeRepository
               ───► │  ManageRecipesUseCase        │
                    │  ManageMenusUseCase          │ ──►  port.out  ───► ConsoleAuditLog
                    │                             │
                    │         Domain              │
                    │                             │
                    └─────────────────────────────┘

  LEFT SIDE  = driving adapters  (they call the application)
  RIGHT SIDE = driven adapters   (the application calls them)
  PORTS      = interfaces that decouple the core from the adapters
```

**The key insight:** `RecipeService` only knows `RecipeRepository` (an interface / port).
It does not know whether data is stored in memory, in a file, or in a database.
Swapping adapters requires changing only `Main` — zero changes to the core.

---

## Dependency Rule — Quick Reference

| Layer | May import from | Must NOT import from |
|-------|----------------|----------------------|
| `domain` | nothing (within this project) | application · infrastructure · presentation |
| `application` | domain · port interfaces | infrastructure · presentation |
| `infrastructure` | domain · application.port.out | presentation |
| `presentation` | application.port.in · domain (read-only) | infrastructure |

---

## Package Map

```
io.crisp
├── Main.java                          ← composition root (wiring only)
│
├── domain/
│   ├── Recipe.java
│   ├── Menu.java
│   ├── Ingredient.java
│   ├── Unit.java
│   ├── RecipeCategory.java
│   └── builder/
│       ├── RecipeBuilder.java
│       └── IngredientBuilder.java
│
├── application/
│   ├── RecipeService.java
│   ├── MenuService.java
│   ├── NutritionCalculator.java
│   ├── RecipeEventListener.java
│   └── port/
│       ├── in/
│       │   ├── ManageRecipesUseCase.java     (Phase 5)
│       │   ├── ManageMenusUseCase.java       (Phase 5)
│       │   ├── AddRecipeCommand.java         (Phase 5)
│       │   └── CreateMenuCommand.java        (Phase 5)
│       └── out/
│           ├── RecipeRepository.java
│           ├── MenuRepository.java
│           └── EventPublisher.java           (Phase 5)
│
├── infrastructure/
│   ├── persistence/
│   │   ├── InMemoryRecipeRepository.java
│   │   ├── InMemoryMenuRepository.java
│   │   └── FileRecipeRepository.java         (Phase 5)
│   └── logging/
│       └── ConsoleAuditLog.java
│
├── presentation/                             (Phase 4)
│   ├── ConsoleRouter.java
│   ├── ConsoleFormatter.java
│   └── command/
│       ├── ConsoleCommandHandler.java
│       ├── AddRecipeCommand.java
│       ├── ListRecipesCommand.java
│       ├── ShowMenuCommand.java
│       └── HelpCommand.java
│
├── factory/
│   ├── RecipeFactory.java
│   ├── RecipeFactoryProvider.java
│   ├── ItalianRecipeFactory.java
│   ├── MexicanRecipeFactory.java
│   └── AmericanRecipeFactory.java
│
└── strategy/
    ├── RecipeSortStrategy.java
    ├── RecipeFilterStrategy.java
    ├── RecipeDisplayStrategy.java
    ├── SortByName.java
    ├── SortByPrepTime.java
    ├── SortByCategory.java
    ├── FilterByCategory.java
    ├── FilterByMaxPrepTime.java
    ├── CompactDisplay.java
    └── DetailedDisplay.java
```

---

## Current Status

| Phase | Status |
|-------|--------|
| Phase 1 — Clean Code + Domain Modeling | ✅ Complete |
| Phase 2 — SOLID Principles + Service Layer | ✅ Complete |
| Phase 3 — Design Patterns | ✅ Complete |
| Phase 4 — Layered Architecture | 🔄 In Progress |
| Phase 5 — Hexagonal Architecture | 🔲 Planned |
| Phase 6 — Testing | 🔄 Ongoing (TDD since Phase 2) |
