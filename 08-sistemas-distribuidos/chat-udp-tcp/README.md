# UDP / TCP Chat — Distributed Systems

This project evolves the original chat to support both the **UDP** protocol (connectionless) and the **TCP** protocol (connection-oriented). The base interfaces were not changed, and `ChatFactory` was extended so the client can create either protocol transparently.

## Structure
- **`TCPReceiver` and `TCPSender`**: new classes that implement the API's `Receiver` and `Sender` interfaces using TCP sockets.
- **`ChatFactory`**: slightly modified (an overload of `build`) to create a TCP connection through a boolean flag, keeping the original signature.
- **`ChatGUI`**: the Swing client, with a checkbox to enable TCP mode and all the visual requirements of the assignment.

---

## How to build and run (IFSULDEMINAS lab)

In the lab, the computers must be on the same local network for the chat to work between two machines. Follow these steps to test it:

### 1. Build
Open a terminal (Command Prompt or PowerShell on Windows / Terminal on Linux) in the project's root folder (`ChatUDP`) and run the command below to compile all Java files:

```bash
javac -d out src/br/edu/ifsuldeminas/sd/chat/*.java src/br/edu/ifsuldeminas/sd/chat/client/*.java
```
This compiles the sources and puts the generated binaries (`.class`) in the `out` folder.

*(Windows note: you can also use `\` as the path separator: `javac -d out src\br\edu\ifsuldeminas\sd\chat\*.java ...`)*

### 2. Run
On the machine that will run the system, start the application with the following command (still in the project's root folder):

```bash
java -cp out br.edu.ifsuldeminas.sd.chat.client.ChatGUI
```
*(The command is the same on Linux and Windows.)*

### 3. Testing on the local network with your partner (example)

Find each machine's IP in the lab (`ipconfig` on Windows or `ip a` on Linux).
Suppose we have **Student A** (Machine 1 — IP `192.168.1.10`) and **Student B** (Machine 2 — IP `192.168.1.11`).

**Student A (Machine 1):**
- **Your name:** Student A
- **Local port:** `5000` *(port where Student A receives messages)*
- **Remote IP:** `192.168.1.11` *(Student B's machine)*
- **Remote port:** `5001` *(port where Student B receives messages)*
- **Protocol:** tick "Usar TCP (Orientado a conexão)" to test TCP, or leave it unticked to test UDP.
- Click **Conectar**.

**Student B (Machine 2):**
- **Your name:** Student B
- **Local port:** `5001` *(the port Student A uses as destination)*
- **Remote IP:** `192.168.1.10` *(Student A's machine)*
- **Remote port:** `5000` *(the port Student A is listening on)*
- **Protocol:** same choice as Student A *(both tick TCP, or both leave it unticked)*.
- Click **Conectar**.

That's it: messages can now be exchanged over UDP or TCP, depending on the option selected in the interface.

---
[⬅ Back to area](../README.md) · [🏠 Home](../../README.md)
