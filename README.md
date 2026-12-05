# J. POO Morgan: Banking System Simulator

[![tests](https://github.com/AnghelescuAlbert/oop-phase1/actions/workflows/tests.yml/badge.svg)](https://github.com/AnghelescuAlbert/oop-phase1/actions/workflows/tests.yml)

A Java backend that simulates a bank: it reads users, exchange rates and commands from JSON,
runs them, and writes the results back as JSON.

Built as a university Object-Oriented Programming assignment (phase one). The course provided
the project scaffold: the test checker and its 20 reference scenarios, the input classes, the
IBAN/card number generators and a starting `Main`. The banking domain (accounts, cards, commands,
transactions, currency conversion)
is my implementation.

## Features

- Classic and savings accounts, with adding funds and account deletion
- Regular and one-time cards (a one-time card is replaced after each payment)
- Online payments, money transfers and split payments
- Automatic currency conversion, including through intermediate currencies
- Minimum balance and card freezing
- Transaction history, account reports and spending reports per merchant

## How it works

```mermaid
flowchart LR
    A[JSON input] --> B[CommandFactory] --> C[Command] --> D[Users, accounts, cards] --> E[JSON output]
    F[ExchangeRateGraph] --> C
```

- **Command + Factory:** each operation is its own class, created from the command name
- **Factory:** also used for account and transaction types
- **Builder:** constructs users and transaction data
- **Graph search:** exchange rates form a weighted graph (JGraphT), and Dijkstra finds a conversion path

**Tech:** Java 21, Maven, Jackson, Lombok, JGraphT

## Run

Requires JDK 21 and Maven. From the repository root:

```bash
mvn package
java -jar target/j-poo-morgan-phase-one-1.0-SNAPSHOT-jar-with-dependencies.jar
```

This runs the scenarios in `input/`, writes to `result/` and compares them with `ref/`.
