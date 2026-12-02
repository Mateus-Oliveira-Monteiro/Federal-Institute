# Multicast / UDP / TCP Chat — Distributed Systems

The final evolution of the chat adds **IP Multicast**, enabling group communication on the network: several peers can talk in the same conversation window at the same time. TCP and UDP are still supported.

## Structure
- **`MulticastReceiver` and `MulticastSender`**: new socket and receiver implementations that call `joinGroup()` on an `InetAddress` to join the multicast group and read messages on threads, without blocking the main GUI.
- **`ChatFactory`**: slightly modified (an extra overload) to create multicast connections.
- **`ChatGUI`**: the Swing client, now with a protocol ComboBox (UDP, TCP, Multicast). For multicast, the message is sent as `[Nickname] text` before being converted to a byte array with `getBytes()`.

---

## How to build and run (IFSULDEMINAS lab)

As before, testing multicast requires all lab computers to be on the same local network, and the network must allow multicast traffic.

### 1. Build
Open a terminal (Command Prompt or PowerShell on Windows / Terminal on Linux) in the project's root folder (`ChatMulticast`) and compile all Java files:

```bash
javac -d out src/br/edu/ifsuldeminas/sd/chat/*.java src/br/edu/ifsuldeminas/sd/chat/client/*.java
```
This compiles the sources and puts the generated binaries (`.class`) in the `out` folder.

*(Windows note: you can also use `\` as the path separator: `javac -d out src\br\edu\ifsuldeminas\sd\chat\*.java ...`)*

### 2. Run
On the machine that will run the system, start the application (still in the project's root folder):

```bash
java -cp out br.edu.ifsuldeminas.sd.chat.client.ChatGUI
```

### 3. Testing the multicast group with the class

Any number of people can join and talk on the same multicast IP and port.

**Settings (every student):**
- **Nickname:** pick a name (e.g. Student A).
- **Protocol:** choose **Multicast** in the ComboBox.
- **Destination/group IP:** a reserved class D IP (the default in the field is `224.0.0.1`, which everyone can use).
- **Remote/group port:** agree on a port (e.g. `1026`). *Important:* everyone in the group must use exactly the same port.
- The **local port** field is disabled, because multicast messages go out and come in through the group's port.
- Click **Conectar**.

Every message a member sends now shows up in the chat of everyone on the network who joined the same group. Java's multicast delivers the packets (datagrams) to all subscribers of that group IP.

---
[⬅ Back to area](../README.md) · [🏠 Home](../../README.md)
