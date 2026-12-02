# Bill of sale v3 — GRASP Information Expert

The sale now creates its own items (`Creator`) and each class computes what it knows (`Information Expert`). Adds polymorphic payment methods (Credit, Debit, Pix).

## Concepts practiced

- GRASP **Information Expert** and **Creator**
- Polymorphism in `Payment`
- In-memory "database" with a `Map`

## Technologies

Java

## How to run

Open the folder in a Java IDE (IntelliJ IDEA, NetBeans or Eclipse) and run the class that contains the `main` method.

Or from the terminal, inside the project folder:

```bash
javac -d out $(find src -name "*.java")
java -cp out view.Main
```

> Original repository: [`nota-de-venda-v3`](https://github.com/Mateus-Oliveira-Monteiro/nota-de-venda-v3) (commit history preserved here via `git subtree`).

---
[⬅ Back to area](../README.md) · [🏠 Home](../../README.md)
