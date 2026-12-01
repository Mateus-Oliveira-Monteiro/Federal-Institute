# 04 · Padrões de projeto e GRASP

Padrões GoF e princípios GRASP aplicados a exemplos práticos. O sistema de **nota de venda** foi evoluído em quatro versões, cada uma aplicando um novo princípio.

| Projeto | Descrição | Tecnologias |
|---|---|---|
| [Command](command) | Casa inteligente com comandos desacoplados | Java |
| [Padrões criacionais](padroes-criacionais) | Abstract Factory, Builder, Factory Method, Prototype e Singleton | Java |
| [Nota de venda v1](nota-de-venda-v1) | Interfaces + fábrica simples | Java |
| [Nota de venda v2](nota-de-venda-v2-bill-of-sale) | Carrinho e cálculo isolado | Java |
| [Nota de venda v3](nota-de-venda-v3) | GRASP Information Expert e Creator | Java |
| [Nota de venda v4](nota-de-venda-v4) | Controller, estoque e formas de pagamento | Java |

## Evolução da nota de venda

```mermaid
timeline
    title Nota de venda — refatorações sucessivas
    v1 : Interfaces para produto e item : SaleFactory
    v2 : Carrinho : Cálculo do total em interface própria
    v3 : Information Expert : Creator : Pagamento polimórfico (Crédito, Débito, Pix)
    v4 : Controller (SaleManager) : Controle de estoque : Desconto e juros por forma de pagamento
```

---
[🏠 Voltar ao início](../README.md)
