# Bill of sale v1 — Factory and interfaces

First version of the bill of sale system: products and items created by a `SaleFactory` and handled through interfaces.

## Concepts practiced

- Programming to interfaces (`InterProduct`, `InterSaleItem`)
- Simple factory (`SaleFactory`)
- Subtotal and total calculation

## Technologies

Java

## How to run

Open the folder in a Java IDE (IntelliJ IDEA, NetBeans or Eclipse) and run the class that contains the `main` method.

Or from the terminal, inside the project folder:

```bash
javac -d out $(find src -name "*.java")
java -cp out view.Main
```

> Original repository: [`nota-de-venda`](https://github.com/Mateus-Oliveira-Monteiro/nota-de-venda) (commit history preserved here via `git subtree`).

---
[⬅ Back to area](../README.md) · [🏠 Home](../../README.md)
