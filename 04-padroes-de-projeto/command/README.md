# Padrão Command — Casa inteligente

Cômodos de uma casa recebem um comando (`SwitchLightsCommand`) e o executam sem conhecer o objeto que realiza a ação (`Light`).

## Conceitos praticados

- Padrão comportamental **Command**
- Desacoplamento entre quem invoca e quem executa

## Tecnologias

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

## Como executar

Abra a pasta em uma IDE Java (IntelliJ IDEA, NetBeans ou Eclipse) e execute a classe que contém o método `main`.

Ou pelo terminal, a partir da pasta do projeto:

```bash
javac -d out $(find src -name "*.java")
java -cp out Main
```

> Repositório original: [`Command-Design`](https://github.com/Mateus-Oliveira-Monteiro/Command-Design) (histórico de commits preservado aqui via `git subtree`).

---
[⬅ Voltar para a área](../README.md) · [🏠 Início](../../README.md)
