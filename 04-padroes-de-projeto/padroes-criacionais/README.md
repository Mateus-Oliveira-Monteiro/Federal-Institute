# Padrões criacionais (GoF)

Os cinco padrões criacionais do *Gang of Four*, cada um em seu pacote, com exemplos do cotidiano.

## Conceitos praticados

- **Abstract Factory** — fabricantes (Asus, MSI) criam famílias de produtos (GPU e monitor)
- **Builder** — construção fluente de um `Car` imutável
- **Factory Method** — restaurantes que criam hambúrgueres de carne ou vegetarianos
- **Prototype** — clonagem de veículos
- **Singleton** — instância única *thread-safe* (`volatile` + *double-checked locking*)

## Tecnologias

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
    AsusManufacturer ..> AsusGpu : cria
    AsusManufacturer ..> AsusMonitor : cria
    MsiManufacturer ..> MsiGpu : cria
    MsiManufacturer ..> MsiMonitor : cria
    class Company{
        <<abstract>>
        +createGpu()
        +createMonitor()
    }
```

## Como executar

Abra a pasta em uma IDE Java (IntelliJ IDEA, NetBeans ou Eclipse) e execute a classe que contém o método `main`.

Ou pelo terminal, a partir da pasta do projeto:

```bash
javac -d out $(find src -name "*.java")
java -cp out Abstract_Factory.Main
```

> Repositório original: [`Creational-Design-Patterns`](https://github.com/Mateus-Oliveira-Monteiro/Creational-Design-Patterns) (histórico de commits preservado aqui via `git subtree`).

---
[⬅ Voltar para a área](../README.md) · [🏠 Início](../../README.md)
