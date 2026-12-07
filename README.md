# FoodVault

A console-based food-ordering kiosk written in Java: customers browse a menu, put together an order and check out.

I built it as a side project to practise Java alongside Clean Code, design patterns and software architecture.

## Features

- Browse the menu, either all dishes or filtered by category
- Add dishes to an order by name and quantity (multi-word names such as `fettuccine alfredo 2` work)
- View the current order with line subtotals and a running total
- Check out or cancel the order
- Exact money handling with `BigDecimal` and currency-aware arithmetic (no floating-point rounding errors)

## Demo

```
Launching Digital Kiosk...
> help
The following commands are available:
browse
order
view-order
checkout
cancel-order
help
> browse
Fettuccine Alfredo .... 7.50 USD
Cheeseburger .......... 2.50 USD

> order cheeseburger 2
[INFO] Added 2x cheeseburger to your order.
> view-order
Order#254110c4-2c4b-40cf-aef8-d0dcde37d4d1
- - - - - - - -
2x Cheeseburger ........ 5.00 USD

- - - - - - - -
Total: 5.00 USD
> checkout
[INFO] Order confirmed for 5.00 USD Thank you!
```

## Architecture

FoodVault follows a **hexagonal (ports & adapters) architecture**:

- **Domain** (`io.crisp.domain`): the core model, such as `Recipe`, `Order` and `Money`. It has no framework or I/O dependencies.
- **Application** (`io.crisp.application`): services that implement the use cases. Input ports (`port.in`) define what the app can do, and output ports (`port.out`) define what it needs from the outside world, such as repositories.
- **Adapters**: the console UI (`io.crisp.presentation`) drives the application, and the in-memory repositories (`io.crisp.infrastructure`) are plugged in behind the output ports.

Dependencies point inward only. `Main` is the composition root and the only class that knows the concrete implementations, so you can swap an adapter (for example, a file-based repository instead of an in-memory one) without touching the core.

Patterns used include Strategy (sorting, filtering, display), Builder, Abstract Factory and Observer.

More detail: [docs/ARCHITECTURE.md](docs/ARCHITECTURE.md)

## Getting started

**Requirements:** JDK 26. You don't need to install Maven, because the included Maven Wrapper downloads it automatically.

Run the tests:

```bash
./mvnw test          # Linux / macOS
.\mvnw.cmd test      # Windows
```

Build and start the kiosk:

```bash
./mvnw compile
java -cp target/classes io.crisp.Main
```

On Windows, use `.\mvnw.cmd compile`. Type `help` to list commands and `exit` to quit.

## Tech stack

Java 26 · Maven · JUnit 5 · Mockito

## Background

FoodVault started as a mentored learning project, built one user story at a time. The roadmap and the lessons learned from each phase are in [docs/BACKLOG.md](docs/BACKLOG.md).

## License

MIT, see [LICENSE](LICENSE).
