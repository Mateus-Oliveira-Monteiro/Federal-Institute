# Loan interest calculator

Windows Forms application that computes the installment, total paid and total interest of a loan using the **Price table** (French amortization).

## Concepts practiced

- Windows Forms and events
- Input conversion and validation
- Financial math

## Technologies

C# · .NET Framework · Windows Forms

## Formula

$$PMT = PV \cdot \frac{i}{1-(1+i)^{-n}}$$

where **PV** is the financed amount, **i** the monthly interest rate and **n** the number of installments.

## How to run

Open the `.sln` file in **Visual Studio** and run with `F5`, or from the terminal with `dotnet run` in the `.csproj` folder (.NET Framework projects require Visual Studio on Windows).

---
[⬅ Back to area](../README.md) · [🏠 Home](../../README.md)
