import pandas as pd
import numpy as np
from sklearn.datasets import load_breast_cancer
from sklearn.model_selection import train_test_split
from sklearn.tree import DecisionTreeClassifier
from sklearn.metrics import accuracy_score
import warnings
warnings.filterwarnings('ignore')

print("="*60)
print("PREDIÇÃO INTERATIVA - CÂNCER DE MAMA")
print("="*60)

data = load_breast_cancer()
df = pd.DataFrame(data.data, columns=data.feature_names)
df['diagnosis'] = data.target

X = df.drop(['diagnosis'], axis=1)
y = df['diagnosis']

X_train, X_test, y_train, y_test = train_test_split(
    X, y, test_size=0.2, random_state=42, stratify=y
)

dt_classifier = DecisionTreeClassifier(random_state=42)
dt_classifier.fit(X_train, y_train)

print("Modelo treinado com sucesso!")
print(f"Acurácia no conjunto de teste: {accuracy_score(y_test, dt_classifier.predict(X_test)):.4f}")

def predict_new_sample():
    """Função para predizer novos dados inseridos pelo usuário"""
    print("\n" + "-"*50)
    print("INSERÇÃO DE NOVOS DADOS PARA PREDIÇÃO")
    print("-"*50)
    
    print("Digite os valores para as seguintes características:")
    print("(Pressione Enter para usar valores médios do dataset)")
    print()
    
    new_data = []
    feature_names = X.columns.tolist()
    important_features = [
        'mean radius', 'mean texture', 'mean perimeter', 
        'mean area', 'mean smoothness', 'mean compactness',
        'mean concavity', 'mean concave points', 'mean symmetry'
    ]
    
    print("CARACTERÍSTICAS PRINCIPAIS:")
    print("-"*30)
    
    user_inputs = {}
    
    for i, feature in enumerate(important_features, 1):
        default_value = X[feature].mean()
        print(f"{i}. {feature.replace('_', ' ').title()}")
        print(f"   Faixa típica: {X[feature].min():.2f} - {X[feature].max():.2f}")
        
        while True:
            try:
                value = input(f"   Valor (padrão: {default_value:.2f}): ").strip()
                if value == "":
                    value = default_value
                    print(f"   → Usando valor padrão: {value:.2f}")
                else:
                    value = float(value)
                    if value < 0:
                        print("   ⚠️  Valor não pode ser negativo. Tente novamente.")
                        continue
                
                user_inputs[feature] = value
                break
                
            except ValueError:
                print("   ⚠️  Valor inválido! Digite um número ou pressione Enter para usar o padrão.")
        
        print()
    
    for feature in feature_names:
        if feature in user_inputs:
            new_data.append(user_inputs[feature])
        else:
            new_data.append(X[feature].mean())
    
    new_sample = np.array(new_data).reshape(1, -1)
    prediction = dt_classifier.predict(new_sample)[0]
    probability = dt_classifier.predict_proba(new_sample)[0]
    
    diagnosis = "Benigno" if prediction == 1 else "Maligno"
    confidence = probability[prediction] * 100
    
    print("="*60)
    print("RESULTADO DA PREDIÇÃO")
    print("="*60)
    print(f"🔍 Diagnóstico Predito: {diagnosis}")
    print(f"📊 Confiança: {confidence:.1f}%")
    print(f"📈 Probabilidades:")
    print(f"   • Maligno: {probability[0]*100:.1f}%")
    print(f"   • Benigno: {probability[1]*100:.1f}%")
    
    if diagnosis == "Maligno":
        print("⚠️  ATENÇÃO: Predição indica possível malignidade!")
        print("   Recomenda-se consulta médica urgente.")
    else:
        print("✅ Predição indica benignidade.")
        print("   Ainda assim, consulte um médico para confirmação.")
    
    print("\n⚕️  IMPORTANTE: Esta é apenas uma predição computacional.")
    print("   SEMPRE consulte um profissional médico qualificado!")
    
    print(f"\n📋 RESUMO DOS DADOS INSERIDOS:")
    print("-"*40)
    for feature in important_features:
        print(f"{feature.replace('_', ' ').title()}: {user_inputs[feature]:.2f}")
    
    return new_sample, prediction, user_inputs

def main():
    while True:
        try:
            predict_new_sample()
            
            print(f"\n" + "="*60)
            continuar = input("Deseja fazer nova predição? (s/n): ").strip().lower()
            if continuar not in ['s', 'sim', 'y', 'yes']:
                break
                
        except KeyboardInterrupt:
            print(f"\n\n👋 Programa interrompido pelo usuário.")
            break
        except Exception as e:
            print(f"❌ Erro inesperado: {e}")
            break
    
    print(f"\n🎯 Programa finalizado. Obrigado por usar a ferramenta!")

if __name__ == "__main__":
    main()
