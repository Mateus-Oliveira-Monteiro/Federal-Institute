# Chat UDP

Primeira versão do chat da disciplina: troca de mensagens ponto a ponto via **UDP** com interface Swing. Evolui depois para [UDP/TCP](../chat-udp-tcp) e [Multicast](../chat-multicast).

## Conceitos praticados

- Sockets UDP (`DatagramSocket`, `DatagramPacket`)
- Thread receptora
- Fábrica de emissores/receptores (`ChatFactory`)
- Swing

## Tecnologias

Java · Swing

## Como executar

Abra a pasta em uma IDE Java (IntelliJ IDEA, NetBeans ou Eclipse) e execute a classe que contém o método `main`.

Ou pelo terminal, a partir da pasta do projeto:

```bash
javac -d out $(find src -name "*.java")
java -cp out br.edu.ifsuldeminas.sd.chat.client.ChatGUI
```

> Repositório original: [`UDP_Chat`](https://github.com/Mateus-Oliveira-Monteiro/UDP_Chat) (histórico de commits preservado aqui via `git subtree`).

---
[⬅ Voltar para a área](../README.md) · [🏠 Início](../../README.md)
