# CRUD Manager

Evolução do Facebook CRUD: além de usuários e posts, gerencia **empresas** e **estações espaciais**, com filtro de codificação de caracteres.

## Conceitos praticados

- CRUD completo de 4 entidades
- Arquitetura MVC + DAO
- Filtros (`CharacterEncodingFilter`)
- Script SQL de criação do banco

## Tecnologias

Java · Servlet/JSP · JSTL · MySQL · Tomcat

## Arquitetura

```mermaid
flowchart LR
    B[Navegador] -- HTTP --> C[Controllers<br/>HttpServlet]
    C --> F{{LoginFilter}}
    C --> D[DAOs<br/>DAOFactory]
    D --> DB[(MySQL)]
    C -- forward --> V[Views JSP + JSTL]
    V --> B
```

## Modelo de dados

```mermaid
erDiagram
    USERS ||--o{ POSTS : escreve
    USERS ||--o{ COMPANIES : trabalhou_em
    USERS ||--o{ ESTACOES : cadastra
```

## Como executar

1. Importe o projeto no **Eclipse** (Dynamic Web Project) ou no IntelliJ.
2. Crie o banco MySQL com o script SQL do projeto.
3. Ajuste usuário e senha na fábrica de conexões.
4. Rode em um **Apache Tomcat 10+** e acesse `http://localhost:8080/<projeto>`.

> Repositório original: [`crud-manager`](https://github.com/Mateus-Oliveira-Monteiro/crud-manager) (histórico de commits preservado aqui via `git subtree`).

---
[⬅ Voltar para a área](../../README.md) · [🏠 Início](../../../README.md)
