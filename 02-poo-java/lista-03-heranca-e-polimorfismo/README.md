# Lista 03 — Herança e polimorfismo

Evolução do sistema bancário da lista anterior com hierarquias de classes, construtores e membros estáticos.

## Conceitos praticados

- Herança (`extends`) e sobrescrita de métodos
- Polimorfismo (`atualiza(taxa)` diferente por tipo de conta)
- Construtores e atributos `static` (contador de contas e portas)
- Autenticação simples (`Gerente.autentica`)

## Tecnologias

Java · NetBeans

## Diagrama de classes (pacote `banco`)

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

## Como executar

Abra a pasta em uma IDE Java (IntelliJ IDEA, NetBeans ou Eclipse) e execute a classe que contém o método `main`.

Ou pelo terminal, a partir da pasta do projeto:

```bash
javac -d out $(find src -name "*.java")
java -cp out <ClassePrincipal>
```

---
[⬅ Voltar para a área](../README.md) · [🏠 Início](../../README.md)
