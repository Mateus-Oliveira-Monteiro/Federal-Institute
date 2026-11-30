# Calculadora de juros de financiamento

Aplicação Windows Forms que calcula parcela, total pago e total de juros de um financiamento pela **Tabela Price**.

## Conceitos praticados

- Windows Forms e eventos
- Conversão e validação de entrada
- Matemática financeira

## Tecnologias

C# · .NET Framework · Windows Forms

## Fórmula usada

$$PMT = PV \cdot \frac{i}{1-(1+i)^{-n}}$$

onde **PV** é o valor financiado, **i** a taxa de juros mensal e **n** o número de parcelas.

## Como executar

Abra o arquivo `.sln` no **Visual Studio** e execute com `F5`, ou pelo terminal com `dotnet run` na pasta do `.csproj` (projetos .NET Framework precisam do Visual Studio no Windows).

---
[⬅ Voltar para a área](../README.md) · [🏠 Início](../../README.md)
