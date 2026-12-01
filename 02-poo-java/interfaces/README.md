# Interfaces — Cálculo de áreas

Exemplo mínimo de interface: formas geométricas que implementam `AreaCalculavel`.

## Conceitos praticados

- Definição e implementação de interfaces
- Polimorfismo por interface

## Tecnologias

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

## Como executar

Abra a pasta em uma IDE Java (IntelliJ IDEA, NetBeans ou Eclipse) e execute a classe que contém o método `main`.

Ou pelo terminal, a partir da pasta do projeto:

```bash
javac -d out $(find src -name "*.java")
java -cp out <ClassePrincipal>
```

---
[⬅ Voltar para a área](../README.md) · [🏠 Início](../../README.md)
