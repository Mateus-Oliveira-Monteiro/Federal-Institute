# Facebook CRUD

Mini social network with user and post registration, login with a session filter and MySQL persistence using the DAO pattern.

## Concepts practiced

- **MVC** architecture with Servlets and JSP
- **DAO** pattern with `DAOFactory`
- Authentication filter (`LoginFilter`)
- JDBC with `PreparedStatement`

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

## How to run

1. Import the project into **Eclipse** (Dynamic Web Project) or IntelliJ.
2. Create the MySQL database with the project's SQL script.
3. Set the user and password in the connection factory.
4. Run it on **Apache Tomcat 10+** and open `http://localhost:8080/<project>`.

> Original repository: [`Facebook-CRUD`](https://github.com/Mateus-Oliveira-Monteiro/Facebook-CRUD) (commit history preserved here via `git subtree`).

---
[⬅ Back to area](../../README.md) · [🏠 Home](../../../README.md)
