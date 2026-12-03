# UDP chat

First version of the course chat: point-to-point messaging over **UDP** with a Swing interface. It later evolves into [UDP/TCP](../chat-udp-tcp) and [Multicast](../chat-multicast).

## Concepts practiced

- UDP sockets (`DatagramSocket`, `DatagramPacket`)
- Receiver thread
- Sender/receiver factory (`ChatFactory`)
- Swing

## Technologies

Java · Swing

## How to run

Open the folder in a Java IDE (IntelliJ IDEA, NetBeans or Eclipse) and run the class that contains the `main` method.

Or from the terminal, inside the project folder:

```bash
javac -d out $(find src -name "*.java")
java -cp out br.edu.ifsuldeminas.sd.chat.client.ChatGUI
```

> Originally developed in the `UDP_Chat` repository and merged here with its full commit history (`git subtree`).

---
[⬅ Back to area](../README.md) · [🏠 Home](../../README.md)
