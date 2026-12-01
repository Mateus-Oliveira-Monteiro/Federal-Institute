# AlMossar — Reservas de restaurante

Aplicação desktop para um restaurante fictício: login, reserva de mesas, listagem com filtro por nome, edição e exclusão de reservas, tudo integrado a um banco MySQL.

## Conceitos praticados

- Windows Forms
- Integração C# + MySQL (ADO.NET / MySql.Data)
- CRUD com filtros
- Modelagem relacional

## Tecnologias

C# · .NET Framework · Windows Forms · MySQL

## Modelo de dados

```mermaid
erDiagram
    MESA ||--o{ RESERVA : recebe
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

## Telas

<img src="https://github.com/Mateus-Oliveira-Monteiro/AlMossar/assets/81173375/3bab975c-a210-49a9-9af4-87d6d8cb64d3" width="400"> <img src="https://github.com/Mateus-Oliveira-Monteiro/AlMossar/assets/81173375/3d25faf3-500c-4b46-b918-ac4f2b92e18f" width="400">
<img src="https://github.com/Mateus-Oliveira-Monteiro/AlMossar/assets/81173375/713c58cb-92de-4b47-875b-c63f5a23d8ec" width="400"> <img src="https://github.com/Mateus-Oliveira-Monteiro/AlMossar/assets/81173375/c3e10285-176b-41e6-8022-788233da6afb" width="400">

## Como executar

1. Importe `AlMossar dump.sql` no MySQL.
2. Abra `SistemaCadastro.sln` no Visual Studio, ajuste a string de conexão e execute.

## Equipe

[Mateus Monteiro](https://github.com/Mateus-Oliveira-Monteiro) · [Leonardo de Paiva](https://github.com/LeonardoBrandao01)

> Repositório original: [`AlMossar`](https://github.com/Mateus-Oliveira-Monteiro/AlMossar) (histórico de commits preservado aqui via `git subtree`).

---
[⬅ Voltar para a área](../README.md) · [🏠 Início](../../README.md)
