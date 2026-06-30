# Currency Converter

A desktop **currency converter** built in **Java Swing**, created as an
Object-Oriented Programming (OOP) course project. It converts between 30+ world
currencies using live exchange rates from the
[apilayer Exchange Rates Data API](https://apilayer.com/marketplace/exchangerates_data-api).

## OOP concepts demonstrated

- **Abstraction / inheritance** — an abstract/base `Currency` type with a
  concrete subclass per currency (`USDollar`, `Euro`, `PakistaniRupee`, …)
- **Polymorphism** — currencies handled uniformly through the `Currency` type
- **Encapsulation** — currency data and behaviour grouped per class
- **Event handling** — Swing UI with action listeners

## Tech stack

- Java (Swing GUI)
- [OkHttp](https://square.github.io/okhttp/) — HTTP client
- [org.json](https://github.com/stleary/JSON-java) — JSON parsing

## Project structure

```
src/
├── Main.java                 # Swing UI + conversion logic
├── org/dc/java/              # One class per supported currency
│   ├── Currency.java
│   ├── UnitedStatesDollar.java
│   ├── Euro.java
│   └── ... (30+ currencies)
└── libraries/                # Bundled JARs (okhttp, okio, json)
```

## Setup

This project calls the apilayer Exchange Rates Data API, which requires a free
API key.

1. Sign up at [apilayer.com](https://apilayer.com/) and get an API key.
2. Open `src/Main.java` and replace the placeholder:
   ```java
   private static final String API_KEY = "YOUR_API_KEY_HERE";
   ```
   with your own key.

> The original key was removed before publishing — supply your own.

## Build & run

The required JARs are in `src/libraries/`. Compile and run with them on the classpath:

```bash
# from the src/ directory
javac -cp "libraries/*" -d ../out Main.java org/dc/java/*.java
java  -cp "../out;libraries/*" Main      # use ':' instead of ';' on macOS/Linux
```

Or open the project in IntelliJ IDEA, add the JARs in `src/libraries/` as
libraries, and run `Main`.
