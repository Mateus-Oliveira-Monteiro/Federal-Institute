# 05 · Desenvolvimento web

Do primeiro site em HTML/CSS (2022) até aplicações Java com Servlets/JSP, padrão DAO e Spring Boot.

| Projeto | Descrição | Tecnologias |
|---|---|---|
| [Primeiro projeto web](front-end/primeiro-projeto-web) | Site de culinária espanhola | HTML · CSS |
| [Seletores CSS](front-end/seletores-css) | Exercício de seletores | HTML · CSS |
| [Meu CV](front-end/meu-cv) | Currículo em HTML | HTML · CSS |
| [Cine SI](front-end/projeto-cinema) | Site de cinema por cidade | HTML · CSS |
| [Loja de carros v1→v3](front-end/loja-carros-v3) | Três iterações de uma vitrine | HTML · CSS |
| [Estudos de JavaScript](front-end/estudos-javascript) | 4 mini-apps com DOM | JavaScript |
| [Controle financeiro](front-end/controle-de-despesas) | Receitas e despesas com `localStorage` | JavaScript |
| [Introdução ao React](front-end/react-introducao) | Formulário que consome API de ML | React · Vite |
| [Servlets](back-end-java/servlets) | Fundamentos de HTTP com Servlets | Jakarta Servlet |
| [Facebook CRUD](back-end-java/facebook-crud) | Usuários e posts com MVC + DAO | Servlet/JSP · MySQL |
| [CRUD Manager](back-end-java/crud-manager) | 4 entidades, filtros e SQL | Servlet/JSP · MySQL |
| [Space Station MVC](back-end-java/space-station-mvc) | Versão web da estação espacial | Servlet/JSP · Maven · MySQL |
| [Spring Space Station](back-end-java/spring-space-station) | CRUD com Spring Boot e Thymeleaf | Spring Boot · JPA · MySQL |

## Evolução do back-end

```mermaid
flowchart LR
    A[Servlets puros<br/>HTTP, sessão, status] --> B[MVC + JSP<br/>Facebook CRUD] --> C[MVC + DAO + filtros<br/>CRUD Manager] --> D[Maven + 10 tabelas<br/>Space Station MVC] --> E[Spring Boot<br/>JPA · Thymeleaf · Validation]
```

O mesmo domínio (estação espacial) aparece em [POO](../02-poo-java/space-station), [Servlets](back-end-java/space-station-mvc), [Spring](back-end-java/spring-space-station) e no repositório separado [php-space-station](https://github.com/Mateus-Oliveira-Monteiro/php-space-station) (PHP + Docker). É uma boa forma de comparar as tecnologias.

---
[🏠 Voltar ao início](../README.md)
