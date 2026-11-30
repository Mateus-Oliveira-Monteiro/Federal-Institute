# Projeto Chat Multicast / UDP / TCP - Sistemas Distribuídos

Este projeto é uma evolução final do chat que agora suporta **IP Multicast**, permitindo uma comunicação grupal na rede, onde vários peers podem interagir com a mesma janela de conversas simultaneamente, além de manter o suporte retroativo a TCP e UDP.

## Estrutura
- **`MulticastReceiver` e `MulticastSender`**: Novas implementações de Sockets e Receivers que invocam `joinGroup()` em um `InetAddress` para participar do grupo Multicast e ler as mensagens enviadas usando Threads, sem bloquear a interface gráfica principal.
- **`ChatFactory`**: Modificado levemente (overload adicional) para instanciar as conexões Multicast.
- **`ChatGUI`**: O cliente Swing que agora inclui o ComboBox de Protocolo (UDP, TCP, Multicast). O formato de envio para Multicast agora anexa `[Nickname] texto` antes de converter para Array de Bytes com `getBytes()`.

---

## Como compilar e executar (Laboratório do IFSULDEMINAS)

Assim como antes, testar o protocolo Multicast exige que todos os computadores do laboratório estejam conectados na mesma rede local que permita tráfego Multicast.

### 1. Compilação
Abra o terminal (Prompt de Comando ou PowerShell no Windows / Terminal no Linux) na pasta raiz deste projeto (`ChatMulticast` na sua Área de Trabalho) e execute o comando abaixo para compilar todos os arquivos Java:

```bash
javac -d out src/br/edu/ifsuldeminas/sd/chat/*.java src/br/edu/ifsuldeminas/sd/chat/client/*.java
```
Este comando compilará os arquivos fonte inserindo os binários (`.class`) criados dentro da pasta `out`.

*(Nota para Windows: Se preferir, pode usar `\` nas barras de diretório: `javac -d out src\br\edu\ifsuldeminas\sd\chat\*.java ...`)*

### 2. Execução
Na máquina que irá executar o sistema, inicie a aplicação com o seguinte comando (estando ainda na pasta raiz do projeto):

```bash
java -cp out br.edu.ifsuldeminas.sd.chat.client.ChatGUI
```

### 3. Como testar no grupo Multicast com a turma

Você pode ter quantas pessoas quiser logadas e comunicando no mesmo IP e Porta Multicast.

**Configuração Geral (Todos os Alunos):**
- **Seu Nickname:** Escolha um nome legal (Ex: Aluno A)
- **Protocolo:** Escolha a opção **Multicast** no ComboBox. 
- **IP Destino/Grupo:** Insira um IP de classe D reservado (O padrão na caixa já estará como `224.0.0.1`, todos podem usar esse).
- **Porta Remota/Grupo:** Escolham juntos uma porta (Ex: `1026`). *Importante:* Todos da turma/grupo devem usar exatamente essa porta.
- A **Porta Local** será desabilitada, pois as mensagens Multicast saem e entram na porta designada para o grupo.
- Clique em **Conectar**.

Agora todas as mensagens que um membro enviar vão aparecer no chat de todo mundo da rede logado no mesmo grupo! O Multicast do Java irá retransmitir os pacotes (Datagramas) enviados para todos os inscritos naquele IP de grupo.

---
[⬅ Voltar para a área](../README.md) · [🏠 Início](../../README.md)
