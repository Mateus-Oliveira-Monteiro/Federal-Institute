# Lista 02 — Classes e objetos

Exercícios de modelagem de classes: banco, casa com portas, contas a pagar e tipos primitivos.

## Conceitos praticados

- Classes, atributos e métodos
- Encapsulamento com getters/setters
- Referências entre objetos (transferência entre contas)
- Tipos primitivos e operadores

## Tecnologias

Java · NetBeans

## Pacotes

| Pacote | Conteúdo |
|---|---|
| `banco` | `Conta`, `Cliente`, `Funcionario` — saque, depósito, transferência e bonificação |
| `casa` | `Casa`, `Porta`, `Pessoa` — estado de objetos e composição |
| `contasPagas` | `Conta`, `Cliente`, `Produto` — controle de vencimentos |
| `sintaxe` | Tipos primitivos e operações aritméticas |

## Como executar

Abra a pasta em uma IDE Java (IntelliJ IDEA, NetBeans ou Eclipse) e execute a classe que contém o método `main`.

Ou pelo terminal, a partir da pasta do projeto:

```bash
javac -d out $(find src -name "*.java")
java -cp out <ClassePrincipal>
```

---
[⬅ Voltar para a área](../README.md) · [🏠 Início](../../README.md)
