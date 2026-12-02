# Service queue (circular queue)

Web customer-service system using a **circular queue** implemented from scratch. Entry date and time are generated automatically, and the waiting time is shown when a customer is served.

## Concepts practiced

- Fixed-size circular queue (head, tail, size)
- Enqueue, dequeue and search by CPF
- Dates and times with `Date`

## Technologies

JavaScript · HTML · CSS

```mermaid
flowchart LR
    subgraph Circular queue
        direction LR
        P0[0: Ana] --> P1[1: Bruno] --> P2[2: Carla] --> P3[3: free] --> P4[4: free] -.-> P0
    end
    I[[head]] -.-> P0
    F[[tail]] -.-> P2
```

## How to run

Open `index.html` in your browser, or use the VS Code **Live Server** extension for automatic reload.

> Original repository: [`Service-Queue`](https://github.com/Mateus-Oliveira-Monteiro/Service-Queue) (commit history preserved here via `git subtree`).

---
[⬅ Back to area](../README.md) · [🏠 Home](../../README.md)
