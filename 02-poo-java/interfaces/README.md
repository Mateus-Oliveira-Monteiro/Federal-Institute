# Interfaces — Area calculation

Minimal interface example: geometric shapes implementing `AreaCalculavel`.

## Concepts practiced

- Defining and implementing interfaces
- Polymorphism through interfaces

## Technologies

Java

```mermaid
classDiagram
    AreaCalculavel <|.. Circulo
    AreaCalculavel <|.. Quadrado
    AreaCalculavel <|.. Retangulo
    class AreaCalculavel{
        <<interface>>
        +calculaArea() double
    }
```

## How to run

Open the folder in a Java IDE (IntelliJ IDEA, NetBeans or Eclipse) and run the class that contains the `main` method.

Or from the terminal, inside the project folder:

```bash
javac -d out $(find src -name "*.java")
java -cp out <MainClass>
```

---
[⬅ Back to area](../README.md) · [🏠 Home](../../README.md)
