# Nota de venda v3 — GRASP Information Expert

A venda passa a criar os próprios itens (`Creator`) e cada classe calcula o que conhece (`Information Expert`). Adiciona formas de pagamento polimórficas (Crédito, Débito, Pix).

## Conceitos praticados

- GRASP **Information Expert** e **Creator**
- Polimorfismo em `Payment`
- "Banco de dados" em memória com `Map`

## Tecnologias

Java

## Como executar

Abra a pasta em uma IDE Java (IntelliJ IDEA, NetBeans ou Eclipse) e execute a classe que contém o método `main`.

Ou pelo terminal, a partir da pasta do projeto:

```bash
javac -d out $(find src -name "*.java")
java -cp out view.Main
```

> Repositório original: [`nota-de-venda-v3`](https://github.com/Mateus-Oliveira-Monteiro/nota-de-venda-v3) (histórico de commits preservado aqui via `git subtree`).

---
[⬅ Voltar para a área](../README.md) · [🏠 Início](../../README.md)
