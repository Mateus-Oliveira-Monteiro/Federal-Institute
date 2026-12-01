# Calculadora RMI

Este projeto implementa uma Calculadora Remota utilizando **Java RMI** (Remote Method Invocation). O projeto consiste em um servidor que realiza operações matemáticas complexas e um cliente com uma interface gráfica (GUI) moderna e agradável construída em Java Swing.

## Operações Suportadas
Além das operações básicas (Adição, Subtração, Multiplicação, Divisão), a calculadora também suporta:
- **Raiz (√)**: Calcula a raiz de um radicando por um índice.
- **Potência (^)**: Calcula a base elevada ao expoente.
- **Porcentagem (%)**: Calcula a porcentagem de um valor.
- **Módulo (Mod)**: Retorna o resto da divisão.
- **Fatorial (n!)**: Calcula o fatorial de um número inteiro (com tratamento para limites e números negativos).
- **Conversão de Base (Dec, Bin, Hex)**: Converte o número atual no display entre as bases Decimal, Binária e Hexadecimal utilizando os botões de seleção ("radio buttons").

## Estrutura dos Arquivos
- `ICalculator.java`: A interface remota que define os métodos disponíveis.
- `CalculatorImpl.java`: A implementação dos métodos matemáticos.
- `CalculatorServer.java`: O servidor RMI que registra o serviço para ser consumido.
- `CalculatorClientGUI.java`: A interface gráfica Swing que se conecta ao servidor.

## Pré-requisitos
- **Java Development Kit (JDK)** versão 8 ou superior instalado.
- Certifique-se de que os comandos `javac` e `java` estão acessíveis via linha de comando (terminal).

## Como Executar

Abra um terminal na pasta do projeto e siga os passos abaixo:

### 1. Compilar os Códigos
Compile todos os arquivos Java utilizando:
```bash
javac *.java
```

### 2. Iniciar o Servidor
Execute a classe do servidor. Isso iniciará o `rmiregistry` internamente na porta `1099` e vinculará a calculadora remota.
```bash
java CalculatorServer
```
Você deverá ver a mensagem: `Servidor RMI da Calculadora pronto e aguardando conexões.`

### 3. Iniciar o Cliente
Abra **um novo terminal** na mesma pasta e execute a classe do cliente:
```bash
java CalculatorClientGUI
```

A interface gráfica da calculadora deverá abrir, e você poderá interagir com as operações!

## Considerações sobre a Interface Gráfica
A interface foi construída seguindo uma estética estilo "Dark Mode" ou visual limpo e sem bordas (`flat design`), buscando simular as calculadoras nativas de sistemas operacionais modernos, mesmo usando recursos nativos limitados do Java Swing.

---
[⬅ Voltar para a área](../README.md) · [🏠 Início](../../README.md)
