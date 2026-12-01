# Backtracking Maze — Rato no labirinto

Um rato precisa chegar ao queijo em um labirinto 14×14. O algoritmo usa **backtracking** recursivo: avança enquanto pode, marca o caminho e volta quando chega a um beco sem saída.

## Conceitos praticados

- Backtracking recursivo
- Matrizes de caracteres como mapa
- Detecção de labirinto sem solução
- Visualização passo a passo do caminho

## Tecnologias

C# · .NET

## Como o algoritmo decide

```mermaid
flowchart TD
    S([Posição atual]) --> Q{É o queijo?}
    Q -- sim --> F([Caminho encontrado 🧀])
    Q -- não --> M[Marca a célula como visitada]
    M --> D{Existe vizinho livre?<br/>cima · direita · baixo · esquerda}
    D -- sim --> R[Chama buscarQueijo no vizinho] --> S
    D -- não --> V[Desmarca e volta<br/>backtrack]
    V --> X{Voltou à origem<br/>sem opções?}
    X -- sim --> N([Labirinto sem solução])
    X -- não --> D
```

<img src="https://github.com/Mateus-Oliveira-Monteiro/Federal-Institute/assets/81173375/00c099c5-3541-4226-8876-8b8bee06e3a4" width="500" alt="Execução do labirinto">

## Como executar

Abra o arquivo `.sln` no **Visual Studio** e execute com `F5`, ou pelo terminal com `dotnet run` na pasta do `.csproj` (projetos .NET Framework precisam do Visual Studio no Windows).

> Repositório original: [`Backtracking-Maze`](https://github.com/Mateus-Oliveira-Monteiro/Backtracking-Maze) (histórico de commits preservado aqui via `git subtree`).

---
[⬅ Voltar para a área](../README.md) · [🏠 Início](../../README.md)
