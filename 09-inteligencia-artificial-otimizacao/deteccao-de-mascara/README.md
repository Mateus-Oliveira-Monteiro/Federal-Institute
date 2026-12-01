# Detecção de máscara no navegador

Classificador de imagem treinado no **Teachable Machine** que, pela webcam e em tempo real, identifica se a pessoa está usando máscara.

## Conceitos praticados

- Transfer learning com Teachable Machine
- Inferência no navegador com TensorFlow.js
- Acesso à webcam

## Tecnologias

JavaScript · TensorFlow.js · Teachable Machine

```mermaid
flowchart LR
    W[Webcam] --> F[Frame] --> M[Modelo TF.js<br/>my_model/] --> P{Probabilidades}
    P --> A[Com máscara]
    P --> B[Sem máscara]
```

## Como executar

Sirva a pasta com um servidor local (o modelo é carregado via `fetch`):

```bash
npx serve .
```

Abra o endereço indicado e permita o acesso à câmera.

> Repositório original: [`mask-detection-IA`](https://github.com/Mateus-Oliveira-Monteiro/mask-detection-IA) (histórico de commits preservado aqui via `git subtree`).

---
[⬅ Voltar para a área](../README.md) · [🏠 Início](../../README.md)
