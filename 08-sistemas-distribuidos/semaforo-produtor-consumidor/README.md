# Produtor-consumidor com semáforos

Duas *threads* compartilham um buffer de uma posição (`Cube`). Dois semáforos garantem que o consumidor só lê depois que o produtor escreve, e vice-versa.

## Conceitos praticados

- Threads em Java
- `java.util.concurrent.Semaphore`
- Exclusão mútua e sincronização
- Problema clássico produtor-consumidor

## Tecnologias

Java

```mermaid
sequenceDiagram
    participant P as Producer
    participant C as Cube (buffer)
    participant K as Consumer
    Note over C: producerSem = 1 · consumerSem = 0
    P->>C: producerSem.acquire()
    P->>C: put(valor)
    P->>C: consumerSem.release()
    K->>C: consumerSem.acquire()
    K->>C: get()
    K->>C: producerSem.release()
```

## Como executar

Abra a pasta em uma IDE Java (IntelliJ IDEA, NetBeans ou Eclipse) e execute a classe que contém o método `main`.

Ou pelo terminal, a partir da pasta do projeto:

```bash
javac -d out $(find src -name "*.java")
java -cp out Main
```

> Repositório original: [`Java-semaphore`](https://github.com/Mateus-Oliveira-Monteiro/Java-semaphore) (histórico de commits preservado aqui via `git subtree`).

---
[⬅ Voltar para a área](../README.md) · [🏠 Início](../../README.md)
