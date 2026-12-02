# Space Station MVC

Web version of the Space Station project: management of astronauts, rockets, missions, fuel, oxygen, specialties, partner companies and reports.

## Concepts practiced

- MVC with Servlets
- One DAO per entity
- Relational modeling (10 tables in MySQL Workbench)
- User login

## Technologies

Java · Servlet/JSP · Maven · MySQL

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

## How to run

1. Import the project into **Eclipse** (Dynamic Web Project) or IntelliJ.
2. Create the MySQL database with `Banco Estacao completo.txt`.
3. Set the user and password in the connection factory.
4. Run it on **Apache Tomcat 10+** and open `http://localhost:8080/<project>`.

> Original repository: [`Space-Station-MVC`](https://github.com/Mateus-Oliveira-Monteiro/Space-Station-MVC) (commit history preserved here via `git subtree`).

---
[⬅ Back to area](../../README.md) · [🏠 Home](../../../README.md)
