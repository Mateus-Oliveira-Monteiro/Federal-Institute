# Space Station MVC

Versão web do projeto Space Station: cadastro de astronautas, foguetes, missões, combustível, oxigênio, especialidades, empresas parceiras e relatórios.

## Conceitos praticados

- MVC com Servlets
- DAOs por entidade
- Modelagem relacional (10 tabelas no MySQL Workbench)
- Login de usuário

## Tecnologias

Java · Servlet/JSP · Maven · MySQL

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
2. Crie o banco MySQL com `Banco Estacao completo.txt`.
3. Ajuste usuário e senha na fábrica de conexões.
4. Rode em um **Apache Tomcat 10+** e acesse `http://localhost:8080/<projeto>`.

> Repositório original: [`Space-Station-MVC`](https://github.com/Mateus-Oliveira-Monteiro/Space-Station-MVC) (histórico de commits preservado aqui via `git subtree`).

---
[⬅ Voltar para a área](../../README.md) · [🏠 Início](../../../README.md)
