# U-Train v1 — Workout app

First version of the team workout app: login, workout plans, exercise execution with a YouTube video and favorites, all stored in **SQLite**. Version 2 lives in the [U_train_v2](https://github.com/Mateus-Oliveira-Monteiro/U_train_v2) repository.

## Concepts practiced

- Local persistence with `SQLiteOpenHelper`
- Lists with `RecyclerView` and Adapters
- Exercise registration
- Teamwork with Git

## Technologies

Java · Android SDK · SQLite

```mermaid
flowchart LR
    L[Login] --> H[Home]
    H --> P[Workout plans]
    P --> E[Exercise execution<br/>video + sets]
    P --> A[Add exercise]
    H --> F[Favorites]
    P & A & F <--> DB[(SQLite utrain.db)]
```

## How to run

Open the folder in **Android Studio**, wait for the Gradle sync and run it on an emulator or device (`Run ▶`).

## Team

[Mateus Monteiro](https://github.com/Mateus-Oliveira-Monteiro) · Arielce Júnior · [Endrio Emanuel](https://github.com/Dryzin) · [Leonardo Brandão](https://github.com/LeonardoBrandao01) · Rafael Rabelo

> Original repository: [`U_train_v1`](https://github.com/Mateus-Oliveira-Monteiro/U_train_v1) (commit history preserved here via `git subtree`).

---
[⬅ Back to area](../README.md) · [🏠 Home](../../README.md)
