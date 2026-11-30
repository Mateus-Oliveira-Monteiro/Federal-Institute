# 03 · Algoritmos e estruturas de dados

Implementações próprias de estruturas clássicas (lista ligada, fila circular, pilha) e algoritmos de ordenação e busca, algumas com interface web.

| Projeto | Descrição | Tecnologias |
|---|---|---|
| [Ordenação genérica](java-sorts) | Bubble, Selection e Insertion com contagem de comparações | Java |
| [Merge Sort](merge-sort) | Divisão e conquista recursiva | Java |
| [Backtracking Maze](backtracking-maze) | Rato encontra o queijo por backtracking | C# |
| [To-Do List](todo-list-lista-ligada) | Lista ligada com prioridade | JavaScript |
| [Fila de atendimento](fila-de-atendimento) | Fila circular com busca por CPF | JavaScript |

## Complexidade dos algoritmos implementados

| Algoritmo / estrutura | Operação principal | Custo |
|---|---|---|
| Bubble / Selection / Insertion | ordenar | O(n²) |
| Merge Sort | ordenar | O(n log n) |
| Lista ligada ordenada | inserir com prioridade | O(n) |
| Fila circular | enfileirar / desenfileirar | O(1) |
| Backtracking no labirinto | encontrar caminho | O(4ⁿ) no pior caso |

```mermaid
xychart-beta
    title "Comparações no pior caso (n elementos)"
    x-axis [10, 20, 40, 80, 160]
    y-axis "comparações"
    line [45, 190, 780, 3160, 12720]
    line [33, 86, 213, 506, 1172]
```
*Linha de cima: algoritmos O(n²) (n·(n−1)/2). Linha de baixo: Merge Sort (n·log₂n).*

---
[🏠 Voltar ao início](../README.md)
