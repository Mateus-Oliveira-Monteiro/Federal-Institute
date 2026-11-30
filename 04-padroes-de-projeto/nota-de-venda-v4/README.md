# Nota de venda v4 — Estoque e formas de pagamento

Versão final: `SaleManager` coordena a venda, verifica e baixa o **estoque** e aplica desconto ou juros conforme a forma de pagamento.

## Conceitos praticados

- GRASP **Controller** (`SaleManager`)
- Baixo acoplamento e alta coesão
- Estratégias de pagamento (`Cash`, `CreditCard`, `DebitCard`)
- Controle de estoque

## Tecnologias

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

## Como executar

Abra a pasta em uma IDE Java (IntelliJ IDEA, NetBeans ou Eclipse) e execute a classe que contém o método `main`.

Ou pelo terminal, a partir da pasta do projeto:

```bash
javac -d out $(find src -name "*.java")
java -cp out view.Main
```

> Repositório original: [`nota-de-venda-v4`](https://github.com/Mateus-Oliveira-Monteiro/nota-de-venda-v4) (histórico de commits preservado aqui via `git subtree`).

---
[⬅ Voltar para a área](../README.md) · [🏠 Início](../../README.md)
