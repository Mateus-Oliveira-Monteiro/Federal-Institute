import pandas as pd
import numpy as np
import matplotlib.pyplot as plt
import seaborn as sns
from sklearn.datasets import load_breast_cancer
from sklearn.model_selection import train_test_split
from sklearn.tree import DecisionTreeClassifier, plot_tree
from sklearn.metrics import accuracy_score, confusion_matrix, classification_report
import warnings
warnings.filterwarnings('ignore')

plt.style.use('default')

print("="*60)
print("ANÁLISE DE CÂNCER DE MAMA - DECISION TREE")
print("="*60)

print("\n1. CARREGAMENTO DO DATASET")
print("-"*40)

data = load_breast_cancer()
df = pd.DataFrame(data.data, columns=data.feature_names)
df['diagnosis'] = data.target

print(f"Dataset carregado com sucesso!")
print(f"Formato do dataset: {df.shape}")
print(f"Colunas: {list(df.columns)}")

print("\nPrimeiras 5 linhas do dataset:")
print(df.head())

print("\n\n2. IDENTIFICAÇÃO DA CLASSE ALVO")
print("-"*40)

print(f"Coluna alvo: 'diagnosis'")
print(f"Valores únicos: {df['diagnosis'].unique()}")
print(f"Contagem de valores:")
print(df['diagnosis'].value_counts())

diagnosis_mapping = {0: 'Maligno', 1: 'Benigno'}
print(f"\nMapeamento atual no sklearn:")
print(f"0 = Maligno, 1 = Benigno")

df['diagnosis_encoded'] = df['diagnosis']
print(f"\nColuna 'diagnosis_encoded' adicionada com valores numéricos")

print("\n\n2.1 PREPROCESSAMENTO")
print("-"*40)

X = df.drop(['diagnosis', 'diagnosis_encoded'], axis=1)
y = df['diagnosis_encoded']

print(f"Features (X): {X.shape}")
print(f"Target (y): {y.shape}")
print(f"\nNomes das features:")
for i, feature in enumerate(X.columns, 1):
    print(f"{i:2d}. {feature}")

print("\n\n3. DIVISÃO DO DATASET")
print("-"*40)

total_records = len(df)
print(f"Total de registros no dataset: {total_records}")

X_train, X_test, y_train, y_test = train_test_split(
    X, y, test_size=0.2, random_state=42, stratify=y
)

print(f"Dados de treino: {X_train.shape[0]} registros ({X_train.shape[0]/total_records*100:.1f}%)")
print(f"Dados de teste: {X_test.shape[0]} registros ({X_test.shape[0]/total_records*100:.1f}%)")

print("\n\n4. TREINAMENTO DO MODELO")
print("-"*40)

dt_classifier_42 = DecisionTreeClassifier(random_state=42)
dt_classifier_42.fit(X_train, y_train)

y_pred_42 = dt_classifier_42.predict(X_test)
accuracy_42 = accuracy_score(y_test, y_pred_42)

print(f"Acurácia com random_state=42: {accuracy_42:.4f}")

dt_classifier_100 = DecisionTreeClassifier(random_state=100)
dt_classifier_100.fit(X_train, y_train)

y_pred_100 = dt_classifier_100.predict(X_test)
accuracy_100 = accuracy_score(y_test, y_pred_100)

print(f"Acurácia com random_state=100: {accuracy_100:.4f}")

print(f"\n*** COMENTÁRIO SOBRE ALTERAÇÃO DO RANDOM_STATE ***")
print(f"A alteração do random_state pode resultar em acurácias diferentes porque:")
print(f"1. O random_state controla a aleatoriedade na construção da árvore")
print(f"2. Diferentes valores podem resultar em diferentes divisões dos nós")
print(f"3. Isso pode levar a diferentes estruturas de árvore e, consequentemente, diferentes performances")
print(f"4. A diferença de acurácia foi: {abs(accuracy_42 - accuracy_100):.4f}")

print("\n\n5. PREDIÇÃO COM NOVOS DADOS")
print("-"*40)

def predict_new_sample():
    """Função para predizer novos dados inseridos pelo usuário"""
    print("Digite os valores para as seguintes características:")
    print("(Pressione Enter para usar valores médios)")
    
    new_data = []
    feature_names = X.columns.tolist()
    
    important_features = ['mean radius', 'mean texture', 'mean perimeter', 
                        'mean area', 'mean smoothness']
    
    for feature in important_features:
        default_value = X[feature].mean()
        try:
            value = input(f"{feature} (padrão: {default_value:.2f}): ")
            if value.strip() == "":
                value = default_value
            else:
                value = float(value)
            new_data.append(value)
        except ValueError:
            print(f"Valor inválido, usando padrão: {default_value:.2f}")
            new_data.append(default_value)
    
    for feature in feature_names:
        if feature not in important_features:
            new_data.append(X[feature].mean())
    
    new_sample = np.array(new_data).reshape(1, -1)
    prediction = dt_classifier_42.predict(new_sample)[0]
    probability = dt_classifier_42.predict_proba(new_sample)[0]
    
    diagnosis = "Benigno" if prediction == 1 else "Maligno"
    confidence = probability[prediction] * 100
    
    print(f"\nResultado da predição:")
    print(f"Diagnóstico: {diagnosis}")
    print(f"Confiança: {confidence:.1f}%")
    
    return new_sample, prediction

print("Função de predição criada. Para usar interativamente,")
print("descomente a linha 'new_sample, prediction = predict_new_sample()' e execute novamente.")

print("\n\n5.1 VISUALIZAÇÃO DA ÁRVORE DE DECISÃO")
print("-"*40)

plt.figure(figsize=(20, 10))
plot_tree(dt_classifier_42, 
        feature_names=X.columns,
        class_names=['Maligno', 'Benigno'],
        filled=True,
        rounded=True,
        fontsize=8,
        max_depth=3)
plt.title('Árvore de Decisão - Diagnóstico de Câncer de Mama', fontsize=16)
plt.tight_layout()
plt.savefig('decision_tree_full.png', dpi=300, bbox_inches='tight')
plt.show()

print("Árvore de decisão visualizada e salva como 'decision_tree_full.png'")

print("\n\n5.2 ANÁLISE DA ALTURA DA ÁRVORE (MAX_DEPTH)")
print("-"*40)

depths = [3, 5, 10, None]
accuracies = []

fig, axes = plt.subplots(2, 2, figsize=(20, 15))
axes = axes.ravel()

for i, depth in enumerate(depths):
    dt_depth = DecisionTreeClassifier(random_state=42, max_depth=depth)
    dt_depth.fit(X_train, y_train)
    
    y_pred_depth = dt_depth.predict(X_test)
    acc = accuracy_score(y_test, y_pred_depth)
    accuracies.append(acc)

    plot_tree(dt_depth,
            feature_names=X.columns,
            class_names=['Maligno', 'Benigno'],
            filled=True,
            rounded=True,
            fontsize=6,
            ax=axes[i])
    
    depth_str = "Sem limite" if depth is None else str(depth)
    axes[i].set_title(f'Max_depth = {depth_str} (Acurácia: {acc:.3f})', fontsize=12)

plt.tight_layout()
plt.savefig('decision_trees_comparison.png', dpi=300, bbox_inches='tight')
plt.show()

print("\nResultados dos diferentes valores de max_depth:")
for depth, acc in zip(depths, accuracies):
    depth_str = "Sem limite" if depth is None else str(depth)
    print(f"Max_depth = {depth_str:10}: Acurácia = {acc:.4f}")

print(f"\n*** COMENTÁRIO SOBRE MAX_DEPTH ***")
print("O parâmetro max_depth influencia significativamente o modelo:")
print("1. max_depth baixo (3): Modelo mais simples, pode ter underfitting")
print("2. max_depth médio (5-10): Balanceamento entre simplicidade e complexidade")
print("3. max_depth alto/None: Modelo complexo, risco de overfitting")
print("4. Na prática, valores muito baixos podem não capturar padrões complexos")
print("5. Valores muito altos podem memorizar ruído nos dados de treino")

print("\n\n6. MATRIZ DE CONFUSÃO")
print("-"*40)

cm = confusion_matrix(y_test, y_pred_42)

plt.figure(figsize=(8, 6))
sns.heatmap(cm, annot=True, fmt='d', cmap='Blues',
            xticklabels=['Maligno', 'Benigno'],
            yticklabels=['Maligno', 'Benigno'])
plt.title('Matriz de Confusão - Decision Tree')
plt.ylabel('Valores Reais')
plt.xlabel('Valores Preditos')
plt.tight_layout()
plt.savefig('confusion_matrix.png', dpi=300, bbox_inches='tight')
plt.show()

print("Matriz de Confusão:")
print(cm)

tn, fp, fn, tp = cm.ravel()
sensitivity = tp / (tp + fn) 
specificity = tn / (tn + fp)  
precision = tp / (tp + fp)    

print(f"\nMétricas detalhadas:")
print(f"Verdadeiros Negativos (TN): {tn}")
print(f"Falsos Positivos (FP): {fp}")
print(f"Falsos Negativos (FN): {fn}")
print(f"Verdadeiros Positivos (TP): {tp}")
print(f"\nSensibilidade (Recall - Benigno): {sensitivity:.3f}")
print(f"Especificidade (Recall - Maligno): {specificity:.3f}")
print(f"Precisão (Benigno): {precision:.3f}")

print(f"\n*** ANÁLISE DOS RESULTADOS DA MATRIZ DE CONFUSÃO ***")
print(f"1. Verdadeiros Positivos ({tp}): Casos benignos corretamente identificados")
print(f"2. Verdadeiros Negativos ({tn}): Casos malignos corretamente identificados")
print(f"3. Falsos Positivos ({fp}): Casos malignos incorretamente classificados como benignos (CRÍTICO)")
print(f"4. Falsos Negativos ({fn}): Casos benignos incorretamente classificados como malignos")
print(f"5. No contexto médico, minimizar FP é crucial para não deixar casos malignos sem tratamento")
print(f"6. A alta especificidade ({specificity:.3f}) indica boa capacidade de detectar casos malignos")

print(f"\nRelatório de Classificação Detalhado:")
print(classification_report(y_test, y_pred_42, target_names=['Maligno', 'Benigno']))

print("\n" + "="*60)
print("ANÁLISE COMPLETA FINALIZADA!")
print("Arquivos gerados:")
print("- decision_tree_full.png")
print("- decision_trees_comparison.png") 
print("- confusion_matrix.png")
print("="*60)
