# 04 · Design patterns and GRASP

GoF patterns and GRASP principles applied to practical examples. The **bill of sale** system was evolved over four versions, each applying a new principle.

| Project | Description | Technologies |
|---|---|---|
| [Command](command) | Smart home with decoupled commands | Java |
| [Creational patterns](padroes-criacionais) | Abstract Factory, Builder, Factory Method, Prototype and Singleton | Java |
| [Bill of sale v1](nota-de-venda-v1) | Interfaces + simple factory | Java |
| [Bill of sale v2](nota-de-venda-v2-bill-of-sale) | Cart and isolated calculation | Java |
| [Bill of sale v3](nota-de-venda-v3) | GRASP Information Expert and Creator | Java |
| [Bill of sale v4](nota-de-venda-v4) | Controller, inventory and payment methods | Java |

## Evolution of the bill of sale

```mermaid
timeline
    title Bill of sale — successive refactorings
    v1 : Interfaces for product and item : SaleFactory
    v2 : Shopping cart : Total calculation in its own interface
    v3 : Information Expert : Creator : Polymorphic payment (Credit, Debit, Pix)
    v4 : Controller (SaleManager) : Inventory control : Discount and interest per payment method
```

---
[🏠 Back to home](../README.md)
