# Algoritmos de ordenação genéricos

Implementação genérica de Bubble Sort, Selection Sort e Insertion Sort com contagem de comparações, ordenando inteiros aleatórios e objetos `Pessoa`.

## Conceitos praticados

- *Generics* e `Comparator<T>` / `Comparable<T>`
- Contagem de comparações para analisar custo
- Ordenação de objetos por critérios diferentes (nome, data de nascimento)

## Tecnologias

Java · NetBeans

## Complexidade

| Algoritmo | Melhor caso | Caso médio | Pior caso | Estável |
|---|---|---|---|---|
| Bubble Sort | O(n) | O(n²) | O(n²) | ✔ |
| Selection Sort | O(n²) | O(n²) | O(n²) | ✘ |
| Insertion Sort | O(n) | O(n²) | O(n²) | ✔ |

## Como executar

Abra a pasta em uma IDE Java (IntelliJ IDEA, NetBeans ou Eclipse) e execute a classe que contém o método `main`.

Ou pelo terminal, a partir da pasta do projeto:

```bash
javac -d out $(find src -name "*.java")
java -cp out javassortaula.JavasSortAula
```

> Repositório original: [`Java-Sorts`](https://github.com/Mateus-Oliveira-Monteiro/Java-Sorts) (histórico de commits preservado aqui via `git subtree`).

---
[⬅ Voltar para a área](../README.md) · [🏠 Início](../../README.md)
