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

| Login | New reservation |
|:---:|:---:|
| <img src="screenshots/01-login.png" width="400" alt="Login screen"> | <img src="screenshots/02-new-reservation.png" width="400" alt="New reservation tab"> |
| **Search (list, remove, edit)** | **Edit reservation** |
| <img src="screenshots/03-search.png" width="400" alt="Search tab with the reservations grid"> | <img src="screenshots/04-edit-reservation.png" width="400" alt="Edit reservation tab"> |

## How to run

1. Import `AlMossar dump.sql` into MySQL.
2. Open `SistemaCadastro.sln` in Visual Studio, adjust the connection string and run.

## Team

[Mateus Monteiro](https://github.com/Mateus-Oliveira-Monteiro) · [Leonardo de Paiva](https://github.com/LeonardoBrandao01)

> Original repository: [`AlMossar`](https://github.com/Mateus-Oliveira-Monteiro/AlMossar) (commit history preserved here via `git subtree`).

---
[⬅ Back to area](../README.md) · [🏠 Home](../../README.md)
