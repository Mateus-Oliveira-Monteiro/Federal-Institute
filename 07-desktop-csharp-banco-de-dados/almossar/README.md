# AlMossar — Restaurant reservations

Desktop application for a fictional restaurant: login, table reservations, list with name filter, editing and deleting reservations, all backed by a MySQL database.

## Concepts practiced

- Windows Forms
- C# + MySQL integration (ADO.NET / MySql.Data)
- CRUD with filters
- Relational modeling

## Technologies

C# · .NET Framework · Windows Forms · MySQL

## Data model

```mermaid
erDiagram
    MESA ||--o{ RESERVA : receives
    MESA {
        int idMesa
        string tipo
    }
    RESERVA {
        int idReserva
        string nome
        string sobrenome
        int quantidadePessoas
        int idMesa
    }
    USUARIO {
        int idusuarios
        string usuario
        string senha_hash
    }
```

## Screens

<img src="https://github.com/Mateus-Oliveira-Monteiro/AlMossar/assets/81173375/3bab975c-a210-49a9-9af4-87d6d8cb64d3" width="400"> <img src="https://github.com/Mateus-Oliveira-Monteiro/AlMossar/assets/81173375/3d25faf3-500c-4b46-b918-ac4f2b92e18f" width="400">
<img src="https://github.com/Mateus-Oliveira-Monteiro/AlMossar/assets/81173375/713c58cb-92de-4b47-875b-c63f5a23d8ec" width="400"> <img src="https://github.com/Mateus-Oliveira-Monteiro/AlMossar/assets/81173375/c3e10285-176b-41e6-8022-788233da6afb" width="400">

## How to run

1. Import `AlMossar dump.sql` into MySQL.
2. Open `SistemaCadastro.sln` in Visual Studio, adjust the connection string and run.

## Team

[Mateus Monteiro](https://github.com/Mateus-Oliveira-Monteiro) · [Leonardo de Paiva](https://github.com/LeonardoBrandao01)

> Original repository: [`AlMossar`](https://github.com/Mateus-Oliveira-Monteiro/AlMossar) (commit history preserved here via `git subtree`).

---
[⬅ Back to area](../README.md) · [🏠 Home](../../README.md)
