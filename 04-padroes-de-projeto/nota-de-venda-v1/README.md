# Nota de venda v1 — Factory e interfaces

Primeira versão do sistema de nota de venda: produtos e itens criados por uma `SaleFactory` e manipulados por interfaces.

## Conceitos praticados

- Programação para interfaces (`InterProduct`, `InterSaleItem`)
- Fábrica simples (`SaleFactory`)
- Cálculo de subtotal e total

## Tecnologias

Java

## Como executar

Abra a pasta em uma IDE Java (IntelliJ IDEA, NetBeans ou Eclipse) e execute a classe que contém o método `main`.

Ou pelo terminal, a partir da pasta do projeto:

```bash
javac -d out $(find src -name "*.java")
java -cp out view.Main
```

> Repositório original: [`nota-de-venda`](https://github.com/Mateus-Oliveira-Monteiro/nota-de-venda) (histórico de commits preservado aqui via `git subtree`).

---
[⬅ Voltar para a área](../README.md) · [🏠 Início](../../README.md)
