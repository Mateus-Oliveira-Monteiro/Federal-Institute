# List 02 — Classes and objects

Class modeling exercises: bank, house with doors, bills to pay and primitive types.

## Concepts practiced

- Classes, attributes and methods
- Encapsulation with getters/setters
- References between objects (transfer between accounts)
- Primitive types and operators

## Technologies

Java · NetBeans

## Packages

| Package | Contents |
|---|---|
| `banco` | `Conta`, `Cliente`, `Funcionario` — withdraw, deposit, transfer and bonus |
| `casa` | `Casa`, `Porta`, `Pessoa` — object state and composition |
| `contasPagas` | `Conta`, `Cliente`, `Produto` — due date tracking |
| `sintaxe` | Primitive types and arithmetic operations |

## How to run

Open the folder in a Java IDE (IntelliJ IDEA, NetBeans or Eclipse) and run the class that contains the `main` method.

Or from the terminal, inside the project folder:

```bash
javac -d out $(find src -name "*.java")
java -cp out <MainClass>
```

---
[⬅ Back to area](../README.md) · [🏠 Home](../../README.md)
