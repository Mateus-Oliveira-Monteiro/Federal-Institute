# Pilha genérica com interface gráfica

Aplicação Swing que registra recordes (nome, tempo e data) em uma **pilha genérica** implementada do zero.

## Conceitos praticados

- Estrutura de dados Pilha com *generics* (`Pilha<T>`)
- `push`, `pop`, `isFull`, `isEmpty`
- Interface gráfica com Swing (NetBeans GUI Builder)
- `LocalDate` para datas

## Tecnologias

Java · Swing · NetBeans

## Como executar

Abra a pasta em uma IDE Java (IntelliJ IDEA, NetBeans ou Eclipse) e execute a classe que contém o método `main`.

Ou pelo terminal, a partir da pasta do projeto:

```bash
javac -d out $(find src -name "*.java")
java -cp out javarecordscontrol.JavaRecord
```

---
[⬅ Voltar para a área](../README.md) · [🏠 Início](../../README.md)
