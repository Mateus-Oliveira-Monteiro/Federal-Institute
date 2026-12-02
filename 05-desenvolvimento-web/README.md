# 05 · Web development

From the first HTML/CSS website (2022) to Java applications with Servlets/JSP, the DAO pattern and Spring Boot.

| Project | Description | Technologies |
|---|---|---|
| [First web project](front-end/primeiro-projeto-web) | Spanish cuisine website | HTML · CSS |
| [CSS selectors](front-end/seletores-css) | Selector exercise | HTML · CSS |
| [My résumé](front-end/meu-cv) | Résumé in HTML | HTML · CSS |
| [Cine SI](front-end/projeto-cinema) | Movie theater website by city | HTML · CSS |
| [Car dealership v1→v3](front-end/loja-carros-v3) | Three iterations of a storefront | HTML · CSS |
| [JavaScript studies](front-end/estudos-javascript) | 4 mini-apps with the DOM | JavaScript |
| [Expense tracker](front-end/controle-de-despesas) | Income and expenses with `localStorage` | JavaScript |
| [Intro to React](front-end/react-introducao) | Form consuming an ML API | React · Vite |
| [Servlets](back-end-java/servlets) | HTTP fundamentals with Servlets | Jakarta Servlet |
| [Facebook CRUD](back-end-java/facebook-crud) | Users and posts with MVC + DAO | Servlet/JSP · MySQL |
| [CRUD Manager](back-end-java/crud-manager) | 4 entities, filters and SQL | Servlet/JSP · MySQL |
| [Space Station MVC](back-end-java/space-station-mvc) | Web version of the space station | Servlet/JSP · Maven · MySQL |
| [Spring Space Station](back-end-java/spring-space-station) | CRUD with Spring Boot and Thymeleaf | Spring Boot · JPA · MySQL |

## Back-end evolution

```mermaid
flowchart LR
    A[Plain Servlets<br/>HTTP, session, status] --> B[MVC + JSP<br/>Facebook CRUD] --> C[MVC + DAO + filters<br/>CRUD Manager] --> D[Maven + 10 tables<br/>Space Station MVC] --> E[Spring Boot<br/>JPA · Thymeleaf · Validation]
```

The same domain (space station) appears in [OOP](../02-poo-java/space-station), [Servlets](back-end-java/space-station-mvc), [Spring](back-end-java/spring-space-station) and in the separate [php-space-station](https://github.com/Mateus-Oliveira-Monteiro/php-space-station) repository (PHP + Docker), which makes it easy to compare the technologies.

---
[🏠 Back to home](../README.md)
