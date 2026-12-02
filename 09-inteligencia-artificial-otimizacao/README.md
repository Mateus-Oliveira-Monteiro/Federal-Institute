# 09 · Artificial intelligence and optimization

Supervised machine learning, in-browser computer vision and metaheuristics.

| Project | Description | Technologies |
|---|---|---|
| [Traveling salesman (GA)](caixeiro-viajante-ag) | Genetic algorithm with permutation chromosomes | Java |
| [Breast cancer](cancer-de-mama-arvore-decisao) | Decision tree on Breast Cancer Wisconsin | Python · scikit-learn |
| [Face mask detection](deteccao-de-mascara) | Webcam image classifier | TensorFlow.js |

## Genetic algorithm (TSP)

```mermaid
flowchart LR
    I[Initial population<br/>random routes] --> A[Evaluation<br/>total distance] --> S[Selection] --> C[Permutation<br/>crossover] --> M[Mutation<br/>city swap] --> A
    A -- stop criterion --> F([Best route])
```

More complete AI and optimization projects live in their own repositories: [Nuclei-Segmentation-AI](https://github.com/Mateus-Oliveira-Monteiro/Nuclei-Segmentation-AI), [adult-income-classificacao](https://github.com/Mateus-Oliveira-Monteiro/adult-income-classificacao), [knapsack_heuristics](https://github.com/Mateus-Oliveira-Monteiro/knapsack_heuristics) and [tp-ceap-anomalias](https://github.com/Mateus-Oliveira-Monteiro/tp-ceap-anomalias).

---
[🏠 Back to home](../README.md)
