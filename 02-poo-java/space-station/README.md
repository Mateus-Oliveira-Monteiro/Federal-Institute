# Space Station — Estação espacial orientada a objetos

Simulação de uma estação espacial criada para praticar os pilares da POO. Cada astronauta criado acrescenta 50 kg/dia ao consumo de oxigênio da estação.

## Conceitos praticados

- Herança e classe abstrata (`Pessoa`)
- Polimorfismo
- Interface (`Relatorio`)
- Construtores
- Exceção personalizada (`RelatorioException`)
- Membros estáticos (consumo de oxigênio compartilhado)

## Tecnologias

Java · UML

## Modelo de classes

```mermaid
classDiagram
    Pessoa <|-- Astronauta
    Pessoa <|-- Controlador
    Relatorio <|.. Astronauta
    Missao --> Foguete
    Missao --> Investimento
    Astronauta ..> Oxigenio : aumenta consumo
    class Pessoa{
        <<abstract>>
        +nome
        +rg
        +dataNasc
    }
    class Relatorio{
        <<interface>>
        +fazerRelatorio(qtdLinhas)
    }
    class Oxigenio{
        -static consumo
        +quantidade
    }
```

O diagrama UML original feito para a disciplina está em [`UML model.png`](UML%20model.png).

## Como executar

Abra a pasta em uma IDE Java (IntelliJ IDEA, NetBeans ou Eclipse) e execute a classe que contém o método `main`.

Ou pelo terminal, a partir da pasta do projeto:

```bash
javac -d out $(find src -name "*.java")
java -cp out estacao_espacial.TesteEstacao
```

## Equipe

[Mateus Monteiro](https://github.com/Mateus-Oliveira-Monteiro) · [Endrio Emanuel](https://github.com/Dryzin)

> Repositório original: [`Space-Station`](https://github.com/Mateus-Oliveira-Monteiro/Space-Station) (histórico de commits preservado aqui via `git subtree`).

---
[⬅ Voltar para a área](../README.md) · [🏠 Início](../../README.md)
