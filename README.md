# 🎓 Information Systems — Academic work

All assignments, exercise lists and projects from my **Information Systems** degree at **IF Sul de Minas (Machado campus)**, plus a few earlier study projects, organized by field.

There are **52 projects** across 9 areas. Each folder has a README explaining what was studied, the concepts applied, diagrams and how to run it.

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

## 🗺️ Map of areas

```mermaid
mindmap
  root((Information<br/>Systems))
    01 Fundamentals
      C: arrays and matrices
      C#: structs and lists
    02 OOP
      Inheritance and polymorphism
      Interfaces and exceptions
    03 Algorithms and DS
      Sorting
      Linked list and circular queue
      Backtracking
    04 Design patterns
      GoF creational
      Command
      GRASP
    05 Web
      HTML, CSS and JS
      Servlets, JSP and DAO
      Spring Boot
    06 Mobile
      Native Android
      Flutter
    07 Desktop and DB
      Windows Forms
      MySQL
    08 Distributed systems
      Threads and semaphores
      UDP, TCP and Multicast
      RMI and serialization
    09 AI and optimization
      Genetic algorithm
      Decision tree
      TensorFlow.js
```

## 📂 Areas

| # | Area | Projects | Main technologies |
|---|---|:---:|---|
| 01 | [Programming fundamentals](01-fundamentos-de-programacao) | 4 | C, C# |
| 02 | [Object-oriented programming](02-poo-java) | 7 | Java, Swing, UML |
| 03 | [Algorithms and data structures](03-algoritmos-estruturas-de-dados) | 5 | Java, C#, JavaScript |
| 04 | [Design patterns and GRASP](04-padroes-de-projeto) | 6 | Java |
| 05 | [Web development](05-desenvolvimento-web) | 15 | HTML/CSS/JS, React, Servlet/JSP, Spring Boot, MySQL |
| 06 | [Mobile development](06-desenvolvimento-mobile) | 4 | Android (Java), SQLite, Flutter |
| 07 | [Desktop and databases](07-desktop-csharp-banco-de-dados) | 2 | C#, Windows Forms, MySQL |
| 08 | [Distributed systems](08-sistemas-distribuidos) | 6 | Java Sockets, RMI, Protobuf, Avro |
| 09 | [AI and optimization](09-inteligencia-artificial-otimizacao) | 3 | Python, scikit-learn, TensorFlow.js |

## 📊 Lines of code by language

```mermaid
pie showData
    title Lines of code (excluding generated files)
    "Java" : 14571
    "CSS" : 3949
    "C#" : 1748
    "HTML" : 1700
    "JavaScript / JSX" : 1190
    "C" : 824
    "Python" : 396
    "Dart" : 197
```

## 🕒 Timeline

```mermaid
timeline
    title How my studies evolved
    2022 : First website (HTML and CSS)
    2023 : Logic in C : Registration systems in C# : AlMossar (C# + MySQL)
    2024 : OOP in Java : Data structures (linked list, circular queue) : GRASP and bill of sale : Front-end
    2025 : GoF patterns : Servlets, JSP and DAO : Spring Boot : Android and Flutter : Decision tree
    2026 : Distributed systems (UDP, TCP, Multicast, RMI) : In-browser computer vision : Genetic algorithm
```

## ⭐ Full projects in their own repositories

The larger projects live in separate repositories with their own documentation:

| Project | Summary |
|---|---|
| [Nuclei-Segmentation-AI](https://github.com/Mateus-Oliveira-Monteiro/Nuclei-Segmentation-AI) · [Front](https://github.com/Mateus-Oliveira-Monteiro/Nuclei-Segmentation-AI-Front) | Cell nuclei segmentation with StarDist, Flask API, React and Azure |
| [adult-income-classificacao](https://github.com/Mateus-Oliveira-Monteiro/adult-income-classificacao) | 6 algorithms × 3 configurations, 10-fold CV and statistical tests |
| [knapsack_heuristics](https://github.com/Mateus-Oliveira-Monteiro/knapsack_heuristics) | Knapsack problem with ILS, Tabu Search and a Genetic Algorithm |
| [tp-ceap-anomalias](https://github.com/Mateus-Oliveira-Monteiro/tp-ceap-anomalias) | Anomaly detection in Brazilian congressional expense reimbursements |
| [php-space-station](https://github.com/Mateus-Oliveira-Monteiro/php-space-station) | PHP + MySQL CRUD containerized with Docker Compose |
| [Flowers](https://github.com/Mateus-Oliveira-Monteiro/Flowers) | IoT irrigation with ESP8266, Firebase, Flutter and Gemini |
| [App_Clima_Back](https://github.com/Mateus-Oliveira-Monteiro/App_Clima_Back) · [Front](https://github.com/Mateus-Oliveira-Monteiro/App_Clima_Front) | Weather forecast: Java BFF for INPE's XML API + React |
| [U_train_v2](https://github.com/Mateus-Oliveira-Monteiro/U_train_v2) | Team Android workout app consuming the Wger API |

## ℹ️ About this organization

Each project was imported from its original repository with `git subtree`, so **its commit history is preserved** (`git log -- <folder>` shows each one's history). Build output (`out/`, `build/`, `target/`, `.class`) and IDE files were removed and are now ignored by [`.gitignore`](.gitignore).
