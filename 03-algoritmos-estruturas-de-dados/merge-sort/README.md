# Merge Sort

Recursive merge sort (divide and conquer).

## Concepts practiced

- Recursion
- Divide and conquer
- Merging sorted subarrays — O(n log n)

## Technologies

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

## How to run

Open the folder in a Java IDE (IntelliJ IDEA, NetBeans or Eclipse) and run the class that contains the `main` method.

Or from the terminal, inside the project folder:

```bash
javac -d out $(find src -name "*.java")
java -cp out MergeSort
```

> Original repository: [`Merge-Sort`](https://github.com/Mateus-Oliveira-Monteiro/Merge-Sort) (commit history preserved here via `git subtree`).

---
[⬅ Back to area](../README.md) · [🏠 Home](../../README.md)
