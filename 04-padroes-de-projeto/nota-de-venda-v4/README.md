# Bill of sale v4 — Inventory and payment methods

Final version: `SaleManager` coordinates the sale, checks and decrements **inventory** and applies a discount or interest depending on the payment method.

## Concepts practiced

- GRASP **Controller** (`SaleManager`)
- Low coupling and high cohesion
- Payment strategies (`Cash`, `CreditCard`, `DebitCard`)
- Inventory control

## Technologies

Java

```mermaid
classDiagram
    Main --> SaleManager
    SaleManager --> Sale
    SaleManager --> Inventory
    Sale "1" *-- "*" SaleItem
    SaleItem --> Product
    Sale --> PaymentMethod
    PaymentMethod <|.. Cash
    PaymentMethod <|.. CreditCard
    PaymentMethod <|.. DebitCard
    Inventory "1" *-- "*" InventoryItem
    class PaymentMethod{
        <<interface>>
        +calculate(valor)
    }
```

## How to run

Open the folder in a Java IDE (IntelliJ IDEA, NetBeans or Eclipse) and run the class that contains the `main` method.

Or from the terminal, inside the project folder:

```bash
javac -d out $(find src -name "*.java")
java -cp out view.Main
```

> Original repository: [`nota-de-venda-v4`](https://github.com/Mateus-Oliveira-Monteiro/nota-de-venda-v4) (commit history preserved here via `git subtree`).

---
[⬅ Back to area](../README.md) · [🏠 Home](../../README.md)
