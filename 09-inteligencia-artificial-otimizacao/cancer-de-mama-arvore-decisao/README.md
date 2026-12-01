# Análise de Câncer de Mama com Decision Tree

Este projeto implementa uma análise completa do dataset Breast Cancer Wisconsin usando Decision Tree Classifier para diagnóstico de câncer de mama.

## 📋 Descrição do Projeto

O projeto aborda todos os aspectos solicitados:

1. **Carregamento do Dataset**: Utilização do dataset Breast Cancer do scikit-learn
2. **Identificação da Classe Alvo**: Mapeamento da variável `diagnosis`
3. **Preprocessamento**: Separação de features e target
4. **Divisão do Dataset**: 80% treino, 20% teste (random_state=42)
5. **Treinamento do Modelo**: DecisionTreeClassifier com diferentes random_states
6. **Predição Interativa**: Interface para inserir novos dados
7. **Visualização da Árvore**: Plots com matplotlib
8. **Análise de Max_Depth**: Comparação de diferentes profundidades
9. **Matriz de Confusão**: Análise detalhada dos erros

## 🗂️ Arquivos do Projeto

- `breast_cancer_analysis.py`: Análise completa e automatizada
- `interactive_prediction.py`: Interface interativa para predições
- `demo_prediction.py`: Demonstração com exemplos específicos
- `decision_tree_full.png`: Visualização da árvore de decisão
- `decision_trees_comparison.png`: Comparação de árvores com diferentes max_depth
- `confusion_matrix.png`: Matriz de confusão visualizada

## 🚀 Como Executar

### Análise Completa

```bash
python breast_cancer_analysis.py
```

### Predição Interativa

```bash
python interactive_prediction.py
```

### Demonstração com Exemplos

```bash
python demo_prediction.py
```

## 📊 Resultados Principais

### Desempenho do Modelo

- **Acurácia**: 91.23%
- **Precisão (Benigno)**: 95.6%
- **Sensibilidade (Benigno)**: 90.3%
- **Especificidade (Maligno)**: 92.9%

### Matriz de Confusão

```
                Predito
Real        Maligno  Benigno
Maligno        39       3     (TN=39, FP=3)
Benigno         7      65     (FN=7, TP=65)
```

### Análise do Max_Depth

- **max_depth=3**: 93.86% (melhor performance)
- **max_depth=5**: 92.11%
- **max_depth=10**: 91.23%
- **sem limite**: 91.23%

## 📈 Características do Dataset

- **Total de registros**: 569
- **Features**: 30 características numéricas
- **Classes**: 0 (Maligno) = 212 casos, 1 (Benigno) = 357 casos
- **Divisão**: 455 treino (80%) + 114 teste (20%)

### Features Principais

1. **mean radius**: Raio médio
2. **mean texture**: Textura média
3. **mean perimeter**: Perímetro médio
4. **mean area**: Área média
5. **mean smoothness**: Suavidade média
6. **mean compactness**: Compacidade média
7. **mean concavity**: Concavidade média
8. **mean concave points**: Pontos côncavos médios
9. **mean symmetry**: Simetria média

## 🔍 Interpretação dos Resultados

### Pontos Fortes do Modelo

- Alta precisão para identificar casos benignos (95.6%)
- Boa especificidade para detectar casos malignos (92.9%)
- Performance consistente com diferentes random_states

### Pontos de Atenção

- **3 Falsos Positivos**: Casos malignos classificados como benignos (CRÍTICO em contexto médico)
- **7 Falsos Negativos**: Casos benignos classificados como malignos

### Impacto do Max_Depth

- **Baixo (3)**: Modelo mais simples, melhor generalização
- **Alto (>10)**: Risco de overfitting, memorização de ruído
- **Ótimo**: Entre 3-5 para este dataset

## ⚕️ Considerações Médicas

**IMPORTANTE**: Esta ferramenta é apenas para fins educacionais e demonstrativos.

- ❌ **NÃO substitui** consulta médica profissional
- ❌ **NÃO deve ser usada** para diagnóstico real
- ✅ **Útil para** aprendizado de machine learning
- ✅ **Demonstra** aplicações de IA na saúde

## 🛠️ Tecnologias Utilizadas

- **Python 3.12**
- **pandas**: Manipulação de dados
- **numpy**: Operações numéricas
- **scikit-learn**: Machine learning
- **matplotlib**: Visualização
- **seaborn**: Visualização estatística

## 📝 Como Usar a Predição Interativa

1. Execute `python interactive_prediction.py`
2. Insira valores para as características principais
3. Pressione Enter para usar valores padrão
4. Veja o resultado da predição com confiança

### Exemplo de Entrada

```
mean radius (padrão: 14.13): 15.5
mean texture (padrão: 19.29): 20.0
mean perimeter (padrão: 91.97): 98.0
...
```

### Exemplo de Saída

```
🔍 Diagnóstico Predito: Benigno
📊 Confiança: 85.2%
📈 Probabilidades:
   • Maligno: 14.8%
   • Benigno: 85.2%
```

## 📊 Gráficos Gerados

1. **decision_tree_full.png**: Árvore completa (limitada a 3 níveis para visualização)
2. **decision_trees_comparison.png**: Comparação de 4 árvores com diferentes max_depth
3. **confusion_matrix.png**: Heatmap da matriz de confusão

## 🎯 Conclusões

- O modelo Decision Tree mostrou boa performance (91.23% acurácia)
- Max_depth=3 ofereceu o melhor equilíbrio simplicidade/performance
- O modelo tem alta precisão para casos benignos
- Importante minimizar falsos positivos em contexto médico
- Ferramenta educacional valiosa para entender classificação médica

---

**Autor**: Análise desenvolvida para atividade acadêmica

**Data**: Setembro 2025

**Objetivo**: Demonstrar aplicação de Machine Learning em diagnóstico médico

---
[⬅ Voltar para a área](../README.md) · [🏠 Início](../../README.md)
