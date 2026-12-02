# 03 · Algorithms and data structures

Hand-made implementations of classic structures (linked list, circular queue, stack) and sorting and search algorithms, some with a web interface.

| Project | Description | Technologies |
|---|---|---|
| [Generic sorting](java-sorts) | Bubble, Selection and Insertion with comparison counting | Java |
| [Merge Sort](merge-sort) | Recursive divide and conquer | Java |
| [Backtracking Maze](backtracking-maze) | A rat finds the cheese through backtracking | C# |
| [To-Do List](todo-list-lista-ligada) | Linked list with priority | JavaScript |
| [Service queue](fila-de-atendimento) | Circular queue with search by CPF | JavaScript |

## Complexity of the implemented algorithms

| Algorithm / structure | Main operation | Cost |
|---|---|---|
| Bubble / Selection / Insertion | sort | O(n²) |
| Merge Sort | sort | O(n log n) |
| Ordered linked list | insert with priority | O(n) |
| Circular queue | enqueue / dequeue | O(1) |
| Maze backtracking | find a path | O(4ⁿ) worst case |

```mermaid
xychart-beta
    title "Worst-case comparisons (n elements)"
    x-axis [10, 20, 40, 80, 160]
    y-axis "comparisons"
    line [45, 190, 780, 3160, 12720]
    line [33, 86, 213, 506, 1172]
```
*Top line: O(n²) algorithms (n·(n−1)/2). Bottom line: Merge Sort (n·log₂n).*

---
[🏠 Back to home](../README.md)
