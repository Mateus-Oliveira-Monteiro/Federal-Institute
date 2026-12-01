# 09 · Inteligência artificial e otimização

Aprendizado de máquina supervisionado, visão computacional no navegador e meta-heurísticas.

| Projeto | Descrição | Tecnologias |
|---|---|---|
| [Caixeiro viajante (AG)](caixeiro-viajante-ag) | Algoritmo genético com cromossomos de permutação | Java |
| [Câncer de mama](cancer-de-mama-arvore-decisao) | Árvore de decisão no Breast Cancer Wisconsin | Python · scikit-learn |
| [Detecção de máscara](deteccao-de-mascara) | Classificador de imagem pela webcam | TensorFlow.js |

## Algoritmo genético (TSP)

```mermaid
flowchart LR
    I[População inicial<br/>rotas aleatórias] --> A[Avaliação<br/>distância total] --> S[Seleção] --> C[Crossover<br/>de permutação] --> M[Mutação<br/>troca de cidades] --> A
    A -- critério de parada --> F([Melhor rota])
```

Projetos mais completos de IA e otimização ficam em repositórios próprios: [Nuclei-Segmentation-AI](https://github.com/Mateus-Oliveira-Monteiro/Nuclei-Segmentation-AI), [adult-income-classificacao](https://github.com/Mateus-Oliveira-Monteiro/adult-income-classificacao), [knapsack_heuristics](https://github.com/Mateus-Oliveira-Monteiro/knapsack_heuristics) e [tp-ceap-anomalias](https://github.com/Mateus-Oliveira-Monteiro/tp-ceap-anomalias).

---
[🏠 Voltar ao início](../README.md)
