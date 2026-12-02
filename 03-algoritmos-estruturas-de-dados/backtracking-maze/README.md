# Backtracking Maze — Rat in a maze

A rat must reach the cheese in a 14×14 maze. The algorithm uses recursive **backtracking**: it moves forward while it can, marks the path and steps back when it hits a dead end.

## Concepts practiced

- Recursive backtracking
- Character matrices as a map
- Detecting unsolvable mazes
- Step-by-step path visualization

## Technologies

C# · .NET

## How the algorithm decides

```mermaid
flowchart TD
    S([Current position]) --> Q{Is it the cheese?}
    Q -- yes --> F([Path found 🧀])
    Q -- no --> M[Mark cell as visited]
    M --> D{Is there a free neighbor?<br/>up · right · down · left}
    D -- yes --> R[Call buscarQueijo on the neighbor] --> S
    D -- no --> V[Unmark and go back<br/>backtrack]
    V --> X{Back at the start<br/>with no options?}
    X -- yes --> N([Maze has no solution])
    X -- no --> D
```

<img src="https://github.com/Mateus-Oliveira-Monteiro/Federal-Institute/assets/81173375/00c099c5-3541-4226-8876-8b8bee06e3a4" width="500" alt="Maze execution">

## How to run

Open the `.sln` file in **Visual Studio** and run with `F5`, or from the terminal with `dotnet run` in the `.csproj` folder (.NET Framework projects require Visual Studio on Windows).

> Original repository: [`Backtracking-Maze`](https://github.com/Mateus-Oliveira-Monteiro/Backtracking-Maze) (commit history preserved here via `git subtree`).

---
[⬅ Back to area](../README.md) · [🏠 Home](../../README.md)
