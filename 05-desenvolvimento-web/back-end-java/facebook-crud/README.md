# Facebook CRUD

Mini rede social com cadastro de usuários e posts, login com filtro de sessão e persistência em MySQL usando o padrão DAO.

## Conceitos praticados

- Arquitetura **MVC** com Servlets e JSP
- Padrão **DAO** com `DAOFactory`
- Filtro de autenticação (`LoginFilter`)
- JDBC com `PreparedStatement`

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

## Como executar

1. Importe o projeto no **Eclipse** (Dynamic Web Project) ou no IntelliJ.
2. Crie o banco MySQL com o script SQL do projeto.
3. Ajuste usuário e senha na fábrica de conexões.
4. Rode em um **Apache Tomcat 10+** e acesse `http://localhost:8080/<projeto>`.

> Repositório original: [`Facebook-CRUD`](https://github.com/Mateus-Oliveira-Monteiro/Facebook-CRUD) (histórico de commits preservado aqui via `git subtree`).

---
[⬅ Voltar para a área](../../README.md) · [🏠 Início](../../../README.md)
