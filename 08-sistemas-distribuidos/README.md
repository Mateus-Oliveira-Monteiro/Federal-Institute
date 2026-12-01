# 08 · Sistemas distribuídos

Comunicação entre processos: threads e semáforos, sockets UDP/TCP, IP Multicast, invocação remota (RMI) e formatos de serialização.

| Projeto | Descrição | Tecnologias |
|---|---|---|
| [Semáforo](semaforo-produtor-consumidor) | Produtor-consumidor com `Semaphore` | Java |
| [Chat UDP](chat-udp) | Chat ponto a ponto sem conexão | Java · Swing |
| [Chat UDP/TCP](chat-udp-tcp) | Escolha de protocolo em tempo de execução | Java · Swing |
| [Chat Multicast](chat-multicast) | Chat em grupo via IP Multicast | Java · Swing |
| [Calculadora RMI](calculadora-rmi) | Operações executadas em servidor remoto | Java RMI · Swing |
| [Serialização](serializacao) | Protobuf, Avro e MessagePack | Java · Maven |

## Evolução do chat

```mermaid
flowchart LR
    U[Chat UDP<br/>DatagramSocket] --> T[Chat UDP/TCP<br/>+ Socket/ServerSocket] --> M[Chat Multicast<br/>+ MulticastSocket · grupos]
```

## Modelos de comunicação estudados

```mermaid
sequenceDiagram
    participant A as Peer A
    participant B as Peer B
    participant G as Grupo multicast
    Note over A,B: UDP — sem conexão
    A-)B: datagrama
    Note over A,B: TCP — orientado a conexão
    A->>B: SYN / conexão
    A->>B: mensagem (entrega garantida e ordenada)
    Note over A,G: Multicast — um para muitos
    A-)G: datagrama para 230.0.0.x
    G-)B: entregue a todos os membros
```

## RMI

```mermaid
flowchart LR
    C[CalculatorClientGUI] -- "lookup('Calculator')" --> R[(RMI Registry)]
    C -- "stub.add(a, b)" --> S[CalculatorImpl<br/>UnicastRemoteObject]
    S -- resultado --> C
```

---
[🏠 Voltar ao início](../README.md)
