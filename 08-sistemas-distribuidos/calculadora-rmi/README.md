# RMI Calculator

A remote calculator built with **Java RMI** (Remote Method Invocation). The project has a server that performs the math operations and a client with a clean graphical interface (GUI) built in Java Swing.

## Supported operations
Besides the basic operations (addition, subtraction, multiplication, division), the calculator supports:
- **Root (√)**: the root of a radicand for a given index.
- **Power (^)**: base raised to an exponent.
- **Percentage (%)**: percentage of a value.
- **Modulo (Mod)**: remainder of a division.
- **Factorial (n!)**: factorial of an integer (with handling of limits and negative numbers).
- **Base conversion (Dec, Bin, Hex)**: converts the number on the display between decimal, binary and hexadecimal using radio buttons.

## Files
- `ICalculator.java`: the remote interface that defines the available methods.
- `CalculatorImpl.java`: the implementation of the math methods.
- `CalculatorServer.java`: the RMI server that registers the service.
- `CalculatorClientGUI.java`: the Swing interface that connects to the server.

## Prerequisites
- **Java Development Kit (JDK)** 8 or later.
- The `javac` and `java` commands available on the command line.

## How to run

Open a terminal in the project folder and follow the steps below.

### 1. Compile
```bash
javac *.java
```

### 2. Start the server
This starts `rmiregistry` internally on port `1099` and binds the remote calculator.
```bash
java CalculatorServer
```
You should see the message `Servidor RMI da Calculadora pronto e aguardando conexões.` ("RMI calculator server ready and waiting for connections").

### 3. Start the client
Open **a new terminal** in the same folder and run:
```bash
java CalculatorClientGUI
```

The calculator window opens and you can use all the operations.

## About the interface
The interface follows a dark, borderless *flat design* that mimics the native calculators of modern operating systems, even with Java Swing's limited native resources.

---
[⬅ Back to area](../README.md) · [🏠 Home](../../README.md)
