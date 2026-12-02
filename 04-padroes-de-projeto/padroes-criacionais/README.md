# Creational patterns (GoF)

The five *Gang of Four* creational patterns, each in its own package, with everyday examples.

## Concepts practiced

- **Abstract Factory** — manufacturers (Asus, MSI) create product families (GPU and monitor)
- **Builder** — fluent construction of an immutable `Car`
- **Factory Method** — restaurants that create beef or veggie burgers
- **Prototype** — cloning vehicles
- **Singleton** — *thread-safe* single instance (`volatile` + *double-checked locking*)

## Technologies

Java

## Abstract Factory

```mermaid
classDiagram
    Company <|-- AsusManufacturer
    Company <|-- MsiManufacturer
    Gpu <|.. AsusGpu
    Gpu <|.. MsiGpu
    Monitor <|.. AsusMonitor
    Monitor <|.. MsiMonitor
    AsusManufacturer ..> AsusGpu : creates
    AsusManufacturer ..> AsusMonitor : creates
    MsiManufacturer ..> MsiGpu : creates
    MsiManufacturer ..> MsiMonitor : creates
    class Company{
        <<abstract>>
        +createGpu()
        +createMonitor()
    }
```

## How to run

Open the folder in a Java IDE (IntelliJ IDEA, NetBeans or Eclipse) and run the class that contains the `main` method.

Or from the terminal, inside the project folder:

```bash
javac -d out $(find src -name "*.java")
java -cp out Abstract_Factory.Main
```

> Original repository: [`Creational-Design-Patterns`](https://github.com/Mateus-Oliveira-Monteiro/Creational-Design-Patterns) (commit history preserved here via `git subtree`).

---
[⬅ Back to area](../README.md) · [🏠 Home](../../README.md)
