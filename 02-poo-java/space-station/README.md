# Space Station — Object-oriented space station

Space station simulation built to practice the OOP pillars. Every astronaut created adds 50 kg/day to the station's oxygen consumption.

## Concepts practiced

- Inheritance and abstract class (`Pessoa`)
- Polymorphism
- Interface (`Relatorio`)
- Constructors
- Custom exception (`RelatorioException`)
- Static members (shared oxygen consumption)

## Technologies

Java · UML

## Class model

```mermaid
classDiagram
    Pessoa <|-- Astronauta
    Pessoa <|-- Controlador
    Relatorio <|.. Astronauta
    Missao --> Foguete
    Missao --> Investimento
    Astronauta ..> Oxigenio : increases consumption
    class Pessoa{
        <<abstract>>
        +nome
        +rg
        +dataNasc
    }
    class Relatorio{
        <<interface>>
        +fazerRelatorio(qtdLinhas)
    }
    class Oxigenio{
        -static consumo
        +quantidade
    }
```

The original UML diagram made for the course is in [`UML model.png`](UML%20model.png).

## How to run

Open the folder in a Java IDE (IntelliJ IDEA, NetBeans or Eclipse) and run the class that contains the `main` method.

Or from the terminal, inside the project folder:

```bash
javac -d out $(find src -name "*.java")
java -cp out estacao_espacial.TesteEstacao
```

## Team

[Mateus Monteiro](https://github.com/Mateus-Oliveira-Monteiro) · [Endrio Emanuel](https://github.com/Dryzin)

> Original repository: [`Space-Station`](https://github.com/Mateus-Oliveira-Monteiro/Space-Station) (commit history preserved here via `git subtree`).

---
[⬅ Back to area](../README.md) · [🏠 Home](../../README.md)
