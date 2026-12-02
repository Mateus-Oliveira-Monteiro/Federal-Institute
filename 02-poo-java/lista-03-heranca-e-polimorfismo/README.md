# List 03 — Inheritance and polymorphism

Evolution of the previous list's banking system with class hierarchies, constructors and static members.

## Concepts practiced

- Inheritance (`extends`) and method overriding
- Polymorphism (`atualiza(taxa)` behaves differently per account type)
- Constructors and `static` attributes (account and door counters)
- Simple authentication (`Gerente.autentica`)

## Technologies

Java · NetBeans

## Class diagram (`banco` package)

```mermaid
classDiagram
    Pessoa <|-- Funcionario
    Funcionario <|-- Gerente
    Funcionario <|-- Diretor
    Conta <|-- ContaCorrente
    Conta <|-- ContaPoupanca
    Conta --> Cliente
    class Pessoa{
        +nome
        +cpf
        +mostra()
    }
    class Funcionario{
        +salario
        +getBonificacao()
    }
    class Gerente{
        +autentica(senha)
    }
    class Conta{
        #saldo
        -static totalDeContas
        +saca()
        +deposita()
        +atualiza(taxa)
    }
```

## How to run

Open the folder in a Java IDE (IntelliJ IDEA, NetBeans or Eclipse) and run the class that contains the `main` method.

Or from the terminal, inside the project folder:

```bash
javac -d out $(find src -name "*.java")
java -cp out <MainClass>
```

---
[⬅ Back to area](../README.md) · [🏠 Home](../../README.md)
