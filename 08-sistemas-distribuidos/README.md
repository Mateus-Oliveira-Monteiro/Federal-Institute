# 08 · Distributed systems

Inter-process communication: threads and semaphores, UDP/TCP sockets, IP Multicast, remote invocation (RMI) and serialization formats.

| Project | Description | Technologies |
|---|---|---|
| [Semaphore](semaforo-produtor-consumidor) | Producer-consumer with `Semaphore` | Java |
| [UDP chat](chat-udp) | Connectionless point-to-point chat | Java · Swing |
| [UDP/TCP chat](chat-udp-tcp) | Protocol chosen at runtime | Java · Swing |
| [Multicast chat](chat-multicast) | Group chat over IP Multicast | Java · Swing |
| [RMI calculator](calculadora-rmi) | Operations executed on a remote server | Java RMI · Swing |
| [Serialization](serializacao) | Protobuf, Avro and MessagePack | Java · Maven |

## Chat evolution

```mermaid
flowchart LR
    U[UDP chat<br/>DatagramSocket] --> T[UDP/TCP chat<br/>+ Socket/ServerSocket] --> M[Multicast chat<br/>+ MulticastSocket · groups]
```

## Communication models studied

```mermaid
sequenceDiagram
    participant A as Peer A
    participant B as Peer B
    participant G as Multicast group
    Note over A,B: UDP — connectionless
    A-)B: datagram
    Note over A,B: TCP — connection-oriented
    A->>B: SYN / connection
    A->>B: message (guaranteed, ordered delivery)
    Note over A,G: Multicast — one to many
    A-)G: datagram to 230.0.0.x
    G-)B: delivered to all members
```

## RMI

```mermaid
flowchart LR
    C[CalculatorClientGUI] -- "lookup('Calculator')" --> R[(RMI Registry)]
    C -- "stub.add(a, b)" --> S[CalculatorImpl<br/>UnicastRemoteObject]
    S -- result --> C
```

---
[🏠 Back to home](../README.md)
