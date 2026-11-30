# Fila de atendimento (fila circular)

Sistema web de atendimento que usa uma **fila circular** implementada do zero. Data e hora de entrada são geradas automaticamente, e ao atender mostra-se o tempo de espera.

## Conceitos praticados

- Fila circular com vetor de tamanho fixo (início, fim, tamanho)
- Enfileirar, desenfileirar e busca por CPF
- Datas e horas com `Date`

## Tecnologias

JavaScript · HTML · CSS

```mermaid
flowchart LR
    subgraph Fila circular
        direction LR
        P0[0: Ana] --> P1[1: Bruno] --> P2[2: Carla] --> P3[3: livre] --> P4[4: livre] -.-> P0
    end
    I[[início]] -.-> P0
    F[[fim]] -.-> P2
```

## Como executar

Abra o `index.html` no navegador, ou use a extensão **Live Server** do VS Code para recarregar automaticamente.

> Repositório original: [`Service-Queue`](https://github.com/Mateus-Oliveira-Monteiro/Service-Queue) (histórico de commits preservado aqui via `git subtree`).

---
[⬅ Voltar para a área](../README.md) · [🏠 Início](../../README.md)
