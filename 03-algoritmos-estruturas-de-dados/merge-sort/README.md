# Merge Sort

Ordenação por intercalação (divisão e conquista) implementada de forma recursiva.

## Conceitos praticados

- Recursão
- Divisão e conquista
- Intercalação de subvetores ordenados — O(n log n)

## Tecnologias

Java

```mermaid
flowchart TD
    A["[38, 27, 43, 3, 9, 82, 10]"] --> B["[38, 27, 43, 3]"] & C["[9, 82, 10]"]
    B --> D["[38, 27]"] & E["[43, 3]"]
    C --> F["[9, 82]"] & G["[10]"]
    D --> H["[27, 38]"]
    E --> I["[3, 43]"]
    F --> J["[9, 82]"]
    H & I --> K["[3, 27, 38, 43]"]
    J & G --> L["[9, 10, 82]"]
    K & L --> M["[3, 9, 10, 27, 38, 43, 82]"]
```

## Como executar

Abra a pasta em uma IDE Java (IntelliJ IDEA, NetBeans ou Eclipse) e execute a classe que contém o método `main`.

Ou pelo terminal, a partir da pasta do projeto:

```bash
javac -d out $(find src -name "*.java")
java -cp out MergeSort
```

> Repositório original: [`Merge-Sort`](https://github.com/Mateus-Oliveira-Monteiro/Merge-Sort) (histórico de commits preservado aqui via `git subtree`).

---
[⬅ Voltar para a área](../README.md) · [🏠 Início](../../README.md)
