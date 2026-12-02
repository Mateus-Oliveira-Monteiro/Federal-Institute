# Producer-consumer with semaphores

Two *threads* share a one-slot buffer (`Cube`). Two semaphores ensure the consumer only reads after the producer writes, and vice versa.

## Concepts practiced

- Threads in Java
- `java.util.concurrent.Semaphore`
- Mutual exclusion and synchronization
- Classic producer-consumer problem

## Technologies

Java

```mermaid
sequenceDiagram
    participant P as Producer
    participant C as Cube (buffer)
    participant K as Consumer
    Note over C: producerSem = 1 · consumerSem = 0
    P->>C: producerSem.acquire()
    P->>C: put(value)
    P->>C: consumerSem.release()
    K->>C: consumerSem.acquire()
    K->>C: get()
    K->>C: producerSem.release()
```

## How to run

Open the folder in a Java IDE (IntelliJ IDEA, NetBeans or Eclipse) and run the class that contains the `main` method.

Or from the terminal, inside the project folder:

```bash
javac -d out $(find src -name "*.java")
java -cp out Main
```

> Original repository: [`Java-semaphore`](https://github.com/Mateus-Oliveira-Monteiro/Java-semaphore) (commit history preserved here via `git subtree`).

---
[⬅ Back to area](../README.md) · [🏠 Home](../../README.md)
