# U-Train v1 — App de treinos

Primeira versão do app de treinos feito em equipe: login, planilhas de treino, execução de exercícios com vídeo do YouTube e favoritos, tudo salvo em **SQLite**. A versão 2 está no repositório [U_train_v2](https://github.com/Mateus-Oliveira-Monteiro/U_train_v2).

## Conceitos praticados

- Persistência local com `SQLiteOpenHelper`
- Listas com `RecyclerView` e Adapters
- Cadastro de exercícios
- Trabalho em equipe com Git

## Tecnologias

Java · Android SDK · SQLite

```mermaid
flowchart LR
    L[Login] --> H[Home]
    H --> P[Planilhas de treino]
    P --> E[Execução do exercício<br/>vídeo + séries]
    P --> A[Adicionar exercício]
    H --> F[Favoritos]
    P & A & F <--> DB[(SQLite utrain.db)]
```

## Como executar

Abra a pasta no **Android Studio**, aguarde a sincronização do Gradle e execute em um emulador ou dispositivo (`Run ▶`).

## Equipe

[Mateus Monteiro](https://github.com/Mateus-Oliveira-Monteiro) · Arielce Júnior · [Endrio Emanuel](https://github.com/Dryzin) · [Leonardo Brandão](https://github.com/LeonardoBrandao01) · Rafael Rabelo

> Repositório original: [`U_train_v1`](https://github.com/Mateus-Oliveira-Monteiro/U_train_v1) (histórico de commits preservado aqui via `git subtree`).

---
[⬅ Voltar para a área](../README.md) · [🏠 Início](../../README.md)
