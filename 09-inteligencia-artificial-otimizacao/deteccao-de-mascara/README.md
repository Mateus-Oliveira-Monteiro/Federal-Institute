# Face mask detection in the browser

Image classifier trained with **Teachable Machine** that uses the webcam to detect, in real time, whether a person is wearing a mask.

## Concepts practiced

- Transfer learning with Teachable Machine
- In-browser inference with TensorFlow.js
- Webcam access

## Technologies

JavaScript · TensorFlow.js · Teachable Machine

```mermaid
flowchart LR
    W[Webcam] --> F[Frame] --> M[TF.js model<br/>my_model/] --> P{Probabilities}
    P --> A[With mask]
    P --> B[Without mask]
```

## How to run

Serve the folder with a local server (the model is loaded via `fetch`):

```bash
npx serve .
```

Open the address shown and allow camera access.

> Original repository: [`mask-detection-IA`](https://github.com/Mateus-Oliveira-Monteiro/mask-detection-IA) (commit history preserved here via `git subtree`).

---
[⬅ Back to area](../README.md) · [🏠 Home](../../README.md)
