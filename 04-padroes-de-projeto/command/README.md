# Command pattern — Smart home

House rooms receive a command (`SwitchLightsCommand`) and execute it without knowing the object that performs the action (`Light`).

## Concepts practiced

- Behavioral pattern **Command**
- Decoupling the invoker from the receiver

## Technologies

Java

```mermaid
classDiagram
    Command <|.. SwitchLightsCommand
    SwitchLightsCommand --> Light : receiver
    Room --> Command : invoker
    Room <|-- Kitchen
    Room <|-- Bedroom
    Room <|-- Bathroom
    Room <|-- LivingRoom
    House o-- Room
    class Command{
        <<interface>>
        +execute()
    }
```

## How to run

Open the folder in a Java IDE (IntelliJ IDEA, NetBeans or Eclipse) and run the class that contains the `main` method.

Or from the terminal, inside the project folder:

```bash
javac -d out $(find src -name "*.java")
java -cp out Main
```

> Original repository: [`Command-Design`](https://github.com/Mateus-Oliveira-Monteiro/Command-Design) (commit history preserved here via `git subtree`).

---
[⬅ Back to area](../README.md) · [🏠 Home](../../README.md)
