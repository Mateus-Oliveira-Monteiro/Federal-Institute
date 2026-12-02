# Breast Cancer Analysis with a Decision Tree

This project performs a complete analysis of the Breast Cancer Wisconsin dataset using a Decision Tree Classifier for breast cancer diagnosis.

## 📋 Project description

The project covers every requested item:

1. **Loading the dataset**: the scikit-learn Breast Cancer dataset
2. **Identifying the target class**: mapping the `diagnosis` variable
3. **Preprocessing**: separating features and target
4. **Splitting the dataset**: 80% training, 20% test (random_state=42)
5. **Training the model**: DecisionTreeClassifier with different random_states
6. **Interactive prediction**: an interface to enter new data
7. **Tree visualization**: plots with matplotlib
8. **Max_depth analysis**: comparing different depths
9. **Confusion matrix**: detailed error analysis

## 🗂️ Project files

- `breast_cancer_analysis.py`: complete, automated analysis
- `interactive_prediction.py`: interactive prediction interface
- `demo_prediction.py`: demo with specific examples
- `decision_tree_full.png`: decision tree visualization
- `decision_trees_comparison.png`: comparison of trees with different max_depth
- `confusion_matrix.png`: confusion matrix plot

## 🚀 How to run

### Complete analysis

```bash
python breast_cancer_analysis.py
```

### Interactive prediction

```bash
python interactive_prediction.py
```

### Demo with examples

```bash
python demo_prediction.py
```

## 📊 Main results

### Model performance

- **Accuracy**: 91.23%
- **Precision (benign)**: 95.6%
- **Sensitivity (benign)**: 90.3%
- **Specificity (malignant)**: 92.9%

### Confusion matrix

```
                Predicted
Actual      Malignant  Benign
Malignant       39        3     (TN=39, FP=3)
Benign           7       65     (FN=7, TP=65)
```

### Max_depth analysis

- **max_depth=3**: 93.86% (best performance)
- **max_depth=5**: 92.11%
- **max_depth=10**: 91.23%
- **no limit**: 91.23%

## 📈 Dataset characteristics

- **Total records**: 569
- **Features**: 30 numeric features
- **Classes**: 0 (malignant) = 212 cases, 1 (benign) = 357 cases
- **Split**: 455 training (80%) + 114 test (20%)

### Main features

1. **mean radius**
2. **mean texture**
3. **mean perimeter**
4. **mean area**
5. **mean smoothness**
6. **mean compactness**
7. **mean concavity**
8. **mean concave points**
9. **mean symmetry**

## 🔍 Interpreting the results

### Model strengths

- High precision when identifying benign cases (95.6%)
- Good specificity when detecting malignant cases (92.9%)
- Consistent performance across different random_states

### Points of attention

- **3 false positives**: malignant cases classified as benign (CRITICAL in a medical context)
- **7 false negatives**: benign cases classified as malignant

### Impact of max_depth

- **Low (3)**: simpler model, better generalization
- **High (>10)**: risk of overfitting, memorizing noise
- **Best**: between 3 and 5 for this dataset

## ⚕️ Medical disclaimer

**IMPORTANT**: this tool is for educational and demonstration purposes only.

- ❌ It does **NOT replace** professional medical advice
- ❌ It must **NOT be used** for real diagnosis
- ✅ **Useful for** learning machine learning
- ✅ **Demonstrates** AI applications in healthcare

## 🛠️ Technologies

- **Python 3.12**
- **pandas**: data manipulation
- **numpy**: numeric operations
- **scikit-learn**: machine learning
- **matplotlib**: visualization
- **seaborn**: statistical visualization

## 📝 Using the interactive prediction

1. Run `python interactive_prediction.py`
2. Enter values for the main features
3. Press Enter to use the default values
4. See the prediction and its confidence

### Sample input

```
mean radius (padrão: 14.13): 15.5
mean texture (padrão: 19.29): 20.0
mean perimeter (padrão: 91.97): 98.0
...
```

*("padrão" = default.)*

### Sample output

```
🔍 Diagnóstico Predito: Benigno
📊 Confiança: 85.2%
📈 Probabilidades:
   • Maligno: 14.8%
   • Benigno: 85.2%
```

*(Predicted diagnosis: benign · confidence 85.2% · probabilities: malignant 14.8%, benign 85.2%.)*

## 📊 Generated charts

1. **decision_tree_full.png**: full tree (limited to 3 levels for readability)
2. **decision_trees_comparison.png**: comparison of 4 trees with different max_depth
3. **confusion_matrix.png**: confusion matrix heatmap

## 🎯 Conclusions

- The decision tree performed well (91.23% accuracy)
- max_depth=3 offered the best balance between simplicity and performance
- The model has high precision for benign cases
- Minimizing false positives is essential in a medical context
- A valuable educational tool for understanding medical classification

---

**Author**: analysis developed for an academic assignment

**Date**: September 2025

**Goal**: demonstrate machine learning applied to medical diagnosis

---
[⬅ Back to area](../README.md) · [🏠 Home](../../README.md)
