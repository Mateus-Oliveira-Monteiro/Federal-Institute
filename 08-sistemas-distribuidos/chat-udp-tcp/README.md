# Projeto Chat UDP / TCP - Sistemas Distribuídos

Este projeto é uma evolução do chat original, agora suportando tanto a comunicação via protocolo **UDP** (não orientado a conexão) quanto via protocolo **TCP** (orientado a conexão). As interfaces bases não foram alteradas e a `ChatFactory` foi estendida para suportar a instanciação de ambos os protocolos de forma transparente para o cliente.

## Estrutura
- **`TCPReceiver` e `TCPSender`**: Novas classes que implementam as interfaces `Receiver` e `Sender` providas pela API utilizando Sockets TCP.
- **`ChatFactory`**: Modificada sutilmente (overload do método `build`) para permitir instanciar a comunicação via TCP através de uma flag booleana, preservando a assinatura original.
- **`ChatGUI`**: O cliente Swing contendo a checkbox para ativar o modo TCP, além de todas as requisições visuais do trabalho.

---

## Como compilar e executar (Laboratório do IFSULDEMINAS)

No laboratório, os computadores precisam estar na mesma rede local para que o chat funcione adequadamente entre duas máquinas diferentes. Siga o passo a passo a seguir para testar:

### 1. Compilação
Abra o terminal (Prompt de Comando ou PowerShell no Windows / Terminal no Linux) na pasta raiz deste projeto (`ChatUDP`) e execute o comando abaixo para compilar todos os arquivos Java:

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
*(No Linux ou Windows, este comando é idêntico)*

### 3. Como testar na rede local com a sua dupla (Exemplo de uso)

Descubram o IP de cada máquina no laboratório (usando `ipconfig` no Windows ou `ip a` no Linux). 
Suponhamos que temos o **Aluno A** (Máquina 1 - IP `192.168.1.10`) e o **Aluno B** (Máquina 2 - IP `192.168.1.11`).

**Configuração do Aluno A (Máquina 1):**
- **Seu Nome:** Aluno A
- **Porta Local:** `5000` *(porta onde o Aluno A vai receber as mensagens)*
- **IP Remoto:** `192.168.1.11` *(IP da máquina do Aluno B)*
- **Porta Remota:** `5001` *(porta onde o Aluno B vai receber as mensagens)*
- **Protocolo:** Marque a caixinha "Usar TCP (Orientado a conexão)" se quiser testar a versão TCP. Senão deixe desmarcado para testar UDP.
- Clique em **Conectar**.

**Configuração do Aluno B (Máquina 2):**
- **Seu Nome:** Aluno B
- **Porta Local:** `5001` *(porta que o Aluno A está usando como destino)*
- **IP Remoto:** `192.168.1.10` *(IP da máquina do Aluno A)*
- **Porta Remota:** `5000` *(porta que o Aluno A está ouvindo)*
- **Protocolo:** Siga a mesma escolha *(ambos devem marcar a caixa do TCP, ou ambos desmarcá-la)*.
- Clique em **Conectar**.

Pronto! Agora as mensagens podem ser trocadas perfeitamente, usando UDP ou TCP de acordo com a seleção na interface gráfica. O comportamento será fluido em qualquer uma das opções.

---
[⬅ Voltar para a área](../README.md) · [🏠 Início](../../README.md)
