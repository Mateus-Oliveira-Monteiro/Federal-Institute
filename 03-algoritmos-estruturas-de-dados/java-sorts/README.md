# Generic sorting algorithms

Generic implementation of Bubble Sort, Selection Sort and Insertion Sort with comparison counting, sorting random integers and `Pessoa` objects.

## Concepts practiced

- *Generics* and `Comparator<T>` / `Comparable<T>`
- Counting comparisons to analyze cost
- Sorting objects by different criteria (name, birth date)

## Technologies

Java · NetBeans

## Complexity

| Algorithm | Best case | Average case | Worst case | Stable |
|---|---|---|---|---|
| Bubble Sort | O(n) | O(n²) | O(n²) | ✔ |
| Selection Sort | O(n²) | O(n²) | O(n²) | ✘ |
| Insertion Sort | O(n) | O(n²) | O(n²) | ✔ |

## How to run

Open the folder in a Java IDE (IntelliJ IDEA, NetBeans or Eclipse) and run the class that contains the `main` method.

Or from the terminal, inside the project folder:

```bash
javac -d out $(find src -name "*.java")
java -cp out javassortaula.JavasSortAula
```

> Original repository: [`Java-Sorts`](https://github.com/Mateus-Oliveira-Monteiro/Java-Sorts) (commit history preserved here via `git subtree`).

---
[⬅ Back to area](../README.md) · [🏠 Home](../../README.md)
