# CRUD Manager

Evolution of Facebook CRUD: besides users and posts, it manages **companies** and **space stations**, with a character-encoding filter.

## Concepts practiced

- Full CRUD for 4 entities
- MVC + DAO architecture
- Filters (`CharacterEncodingFilter`)
- Database creation SQL script

## Technologies

Java · Servlet/JSP · JSTL · MySQL · Tomcat

## Architecture

```mermaid
flowchart LR
    B[Browser] -- HTTP --> C[Controllers<br/>HttpServlet]
    C --> F{{LoginFilter}}
    C --> D[DAOs<br/>DAOFactory]
    D --> DB[(MySQL)]
    C -- forward --> V[JSP + JSTL views]
    V --> B
```

## Data model

```mermaid
erDiagram
    USERS ||--o{ POSTS : writes
    USERS ||--o{ COMPANIES : worked_at
    USERS ||--o{ ESTACOES : registers
```

## How to run

1. Import the project into **Eclipse** (Dynamic Web Project) or IntelliJ.
2. Create the MySQL database with the project's SQL script.
3. Set the user and password in the connection factory.
4. Run it on **Apache Tomcat 10+** and open `http://localhost:8080/<project>`.

> Original repository: [`crud-manager`](https://github.com/Mateus-Oliveira-Monteiro/crud-manager) (commit history preserved here via `git subtree`).

---
[⬅ Back to area](../../README.md) · [🏠 Home](../../../README.md)
