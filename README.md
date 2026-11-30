# 🎓 Sistemas de Informação — Trabalhos acadêmicos

Todos os trabalhos, listas de exercícios e projetos das disciplinas do curso de **Sistemas de Informação no IF Sul de Minas (campus Machado)**, junto com alguns projetos de estudo anteriores. Estão organizados por área de conhecimento.

São **52 projetos** em 9 áreas. Cada pasta tem um README explicando o que foi estudado, os conceitos aplicados, diagramas e como executar.

![Java](https://img.shields.io/badge/Java-ED8B00?logo=openjdk&logoColor=white)
![C#](https://img.shields.io/badge/C%23-512BD4?logo=dotnet&logoColor=white)
![C](https://img.shields.io/badge/C-A8B9CC?logo=c&logoColor=black)
![JavaScript](https://img.shields.io/badge/JavaScript-F7DF1E?logo=javascript&logoColor=black)
![React](https://img.shields.io/badge/React-20232A?logo=react&logoColor=61DAFB)
![Python](https://img.shields.io/badge/Python-3776AB?logo=python&logoColor=white)
![Spring](https://img.shields.io/badge/Spring%20Boot-6DB33F?logo=springboot&logoColor=white)
![Android](https://img.shields.io/badge/Android-3DDC84?logo=android&logoColor=white)
![Flutter](https://img.shields.io/badge/Flutter-02569B?logo=flutter&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-4479A1?logo=mysql&logoColor=white)

---

## 🗺️ Mapa das áreas

```mermaid
mindmap
  root((Sistemas de<br/>Informação))
    01 Fundamentos
      C: vetores e matrizes
      C#: structs e listas
    02 POO
      Herança e polimorfismo
      Interfaces e exceções
    03 Algoritmos e ED
      Ordenação
      Lista ligada e fila circular
      Backtracking
    04 Padrões de projeto
      GoF criacionais
      Command
      GRASP
    05 Web
      HTML, CSS e JS
      Servlets, JSP e DAO
      Spring Boot
    06 Mobile
      Android nativo
      Flutter
    07 Desktop e BD
      Windows Forms
      MySQL
    08 Sistemas distribuídos
      Threads e semáforos
      UDP, TCP e Multicast
      RMI e serialização
    09 IA e otimização
      Algoritmo genético
      Árvore de decisão
      TensorFlow.js
```

## 📂 Áreas

| # | Área | Projetos | Principais tecnologias |
|---|---|:---:|---|
| 01 | [Fundamentos de programação](01-fundamentos-de-programacao) | 4 | C, C# |
| 02 | [Programação orientada a objetos](02-poo-java) | 7 | Java, Swing, UML |
| 03 | [Algoritmos e estruturas de dados](03-algoritmos-estruturas-de-dados) | 5 | Java, C#, JavaScript |
| 04 | [Padrões de projeto e GRASP](04-padroes-de-projeto) | 6 | Java |
| 05 | [Desenvolvimento web](05-desenvolvimento-web) | 15 | HTML/CSS/JS, React, Servlet/JSP, Spring Boot, MySQL |
| 06 | [Desenvolvimento mobile](06-desenvolvimento-mobile) | 4 | Android (Java), SQLite, Flutter |
| 07 | [Desktop e banco de dados](07-desktop-csharp-banco-de-dados) | 2 | C#, Windows Forms, MySQL |
| 08 | [Sistemas distribuídos](08-sistemas-distribuidos) | 6 | Java Sockets, RMI, Protobuf, Avro |
| 09 | [IA e otimização](09-inteligencia-artificial-otimizacao) | 3 | Python, scikit-learn, TensorFlow.js |

## 📊 Linhas de código por linguagem

```mermaid
pie showData
    title Linhas de código (sem arquivos gerados)
    "Java" : 14571
    "CSS" : 3949
    "C#" : 1748
    "HTML" : 1700
    "JavaScript / JSX" : 1190
    "C" : 824
    "Python" : 396
    "Dart" : 197
```

## 🕒 Linha do tempo

```mermaid
timeline
    title Evolução dos estudos
    2022 : Primeiro site (HTML e CSS)
    2023 : Lógica em C : Sistemas de cadastro em C# : AlMossar (C# + MySQL)
    2024 : POO em Java : Estruturas de dados (lista ligada, fila circular) : GRASP e nota de venda : Front-end
    2025 : Padrões GoF : Servlets, JSP e DAO : Spring Boot : Android e Flutter : Árvore de decisão
    2026 : Sistemas distribuídos (UDP, TCP, Multicast, RMI) : Visão computacional no navegador : Algoritmo genético
```

## ⭐ Projetos completos em repositórios próprios

Os projetos maiores ficam em repositórios separados, com documentação própria:

| Projeto | Resumo |
|---|---|
| [Nuclei-Segmentation-AI](https://github.com/Mateus-Oliveira-Monteiro/Nuclei-Segmentation-AI) · [Front](https://github.com/Mateus-Oliveira-Monteiro/Nuclei-Segmentation-AI-Front) | Segmentação de núcleos celulares com StarDist, API Flask, React e Azure |
| [adult-income-classificacao](https://github.com/Mateus-Oliveira-Monteiro/adult-income-classificacao) | 6 algoritmos × 3 configurações, CV 10-fold e testes estatísticos |
| [knapsack_heuristics](https://github.com/Mateus-Oliveira-Monteiro/knapsack_heuristics) | Problema da mochila com ILS, Busca Tabu e Algoritmo Genético |
| [tp-ceap-anomalias](https://github.com/Mateus-Oliveira-Monteiro/tp-ceap-anomalias) | Detecção de anomalias nos gastos da Cota Parlamentar |
| [php-space-station](https://github.com/Mateus-Oliveira-Monteiro/php-space-station) | CRUD em PHP + MySQL conteinerizado com Docker Compose |
| [Flowers](https://github.com/Mateus-Oliveira-Monteiro/Flowers) | Irrigação IoT com ESP8266, Firebase, Flutter e Gemini |
| [App_Clima_Back](https://github.com/Mateus-Oliveira-Monteiro/App_Clima_Back) · [Front](https://github.com/Mateus-Oliveira-Monteiro/App_Clima_Front) | Previsão do tempo: Java como BFF da API XML do INPE + React |
| [U_train_v2](https://github.com/Mateus-Oliveira-Monteiro/U_train_v2) | App Android de treinos em equipe consumindo a API Wger |

## ℹ️ Sobre esta organização

Cada projeto veio do seu repositório original via `git subtree`, então **o histórico de commits foi preservado** (`git log -- <pasta>` mostra a história de cada um). Arquivos de build (`out/`, `build/`, `target/`, `.class`) e de IDE foram removidos e passam a ser ignorados pelo [`.gitignore`](.gitignore).
