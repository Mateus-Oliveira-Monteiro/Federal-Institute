# Algoritmo Genético para o Problema do Caixeiro Viajante (TSP)

## 📋 Descrição do Projeto

Este projeto implementa um **Algoritmo Genético (AG)** para resolver o **Problema do Caixeiro Viajante (TSP - Traveling Salesman Problem)**, onde o objetivo é encontrar o caminho de menor custo (menor distância total) que visita todas as cidades exatamente uma vez e retorna à cidade inicial.

O algoritmo foi adaptado de uma implementação original para o problema da mochila, modificando a representação dos cromossomos e os operadores genéticos para trabalhar com permutações de cidades.

---

## 🏗️ Estrutura do Projeto

O projeto é composto por três arquivos principais:

### 1. **Cidade.java**
Representa uma cidade no problema do TSP.

**Atributos:**
- `nome` (String): Nome da cidade
- `x` (double): Coordenada X da cidade
- `y` (double): Coordenada Y da cidade

**Métodos principais:**
- `getNome()`: Retorna o nome da cidade
- `getX()`, `getY()`: Retorna as coordenadas da cidade
- `distanciaPara(Cidade outra)`: Calcula a distância euclidiana até outra cidade
- `equals()` e `hashCode()`: Implementados para permitir comparação entre cidades
- `toString()`: Retorna representação textual da cidade

### 2. **AGtsp.java**
Implementa o algoritmo genético para resolver o TSP.

**Atributos principais:**
- `cidades`: Lista de todas as cidades a serem visitadas
- `populacao`: Lista de cromossomos (cada um representa uma rota)
- `tamPopulacao`: Tamanho da população
- `probMutacao`: Probabilidade de mutação (%)
- `qtdeCruzamentos`: Número de cruzamentos por geração
- `numeroGeracoes`: Número de gerações a executar

**Métodos principais:**
- `carregarCidades(String arquivo)`: Lê as cidades do arquivo CSV
- `criarCromossomo()`: Cria uma permutação aleatória de cidades
- `criarPopulacao()`: Inicializa a população com cromossomos aleatórios
- `fitness(ArrayList<Cidade> cromossomo)`: Calcula o fitness (inverso da distância total)
- `cruzamentoPMX()`: Realiza cruzamento PMX entre dois pais
- `mutacao()`: Aplica mutação por troca de posições
- `operadoresGeneticos()`: Aplica seleção, cruzamento e mutação
- `executar()`: Loop principal do algoritmo genético

### 3. **cidades.csv**
Arquivo CSV contendo as cidades brasileiras com suas coordenadas.

**Formato:**
```
NomeDaCidade,coordenadaX,coordenadaY
```

**Exemplo:**
```
São Paulo,74,61
Rio de Janeiro,86,54
Belo Horizonte,82,64
```

---

## 🧬 Como Funciona o Algoritmo Genético

### 1. **Representação do Cromossomo**
Cada cromossomo é uma **permutação de cidades**, representando uma rota completa que visita todas as cidades.

**Exemplo:**
```
[São Paulo, Rio de Janeiro, Belo Horizonte, Brasília, ...]
```

### 2. **Função Fitness**
O fitness é calculado como o **inverso da distância total** da rota:

```
fitness = 1 / distância_total
```

- **Menor distância** → **Maior fitness** → **Melhor solução**
- A distância total inclui o retorno à cidade inicial (ciclo fechado)

### 3. **Seleção por Roleta**
Os indivíduos são selecionados proporcionalmente ao seu fitness:
- Indivíduos com melhor fitness têm maior probabilidade de serem selecionados
- A roleta virtual contém múltiplas cópias de cada indivíduo proporcionalmente ao seu fitness

### 4. **Cruzamento PMX (Partially Mapped Crossover)**
Técnica específica para permutações que garante filhos válidos:

**Exemplo de PMX:**
```
Pais:
Pai1: [A B C H E F G D]
Pai2: [H G F E D C B A]

1. Escolher dois pontos de corte (ex: posições 2 a 5)
2. Copiar segmento do Pai2 para Filho1:
   Filho1: [_ _ C H E F _ _]

3. Preencher restante com genes do Pai1, respeitando a permutação
   (sem duplicatas, usando mapeamento quando necessário)
   Filho1: [A B C H E F G D]
```

### 5. **Mutação por Troca (Swap)**
Troca aleatória de duas cidades na rota:

```
Antes:  [A B C D E F]
Depois: [A D C B E F]  (trocou B e D)
```

### 6. **Elitismo**
O melhor indivíduo de cada geração é preservado automaticamente na próxima geração.

### 7. **Evolução**
O algoritmo executa por um número definido de gerações:
1. Criar população inicial aleatória
2. Para cada geração:
   - Avaliar fitness de todos os indivíduos
   - Criar roleta de seleção
   - Gerar nova população via cruzamento e mutação
   - Aplicar elitismo
3. Retornar a melhor solução encontrada

---

## 🚀 Como Executar o Projeto

### Pré-requisitos
- **Java JDK 8** ou superior instalado
- Arquivo `cidades.csv` no mesmo diretório dos arquivos `.java`

### Passo 1: Compilar o Projeto
Abra o terminal na pasta do projeto e execute:

```bash
javac AGtsp.java Cidade.java
```

### Passo 2: Executar o Algoritmo
```bash
java AGtsp
```

### Parâmetros Configuráveis
No método `main()` da classe `AGtsp`, você pode ajustar os parâmetros:

```java
AGtsp ag = new AGtsp(
    50,   // Tamanho da população
    5,    // Probabilidade de mutação (5%)
    10,   // Número de cruzamentos
    100   // Número de gerações
);
```

**Recomendações:**
- **População maior** (100-200): Maior diversidade, mas mais lento
- **Mutação baixa** (2-10%): Evita convergência prematura
- **Mais gerações** (500-1000): Melhores resultados, mas mais tempo

---

## 📊 Exemplo de Saída

```
=== População Inicial ===
Carregada: São Paulo (74.0, 61.0)
Carregada: Rio de Janeiro (86.0, 54.0)
...
Carregada: Londrina (62.0, 52.0)
Melhor da geração 0: Distância = 823.45

Geração 10: Melhor distância = 687.23
Geração 20: Melhor distância = 612.89
Geração 30: Melhor distância = 578.34
...
Geração 100: Melhor distância = 524.67

=== Melhor solução encontrada ===
Rota:
São Paulo -> Campinas -> Londrina -> Curitiba -> Florianópolis ->
Porto Alegre -> Campo Grande -> Cuiabá -> Porto Velho -> Rio Branco ->
Boa Vista -> Macapá -> Belém -> Manaus -> Palmas -> Brasília ->
Goiânia -> Uberlândia -> Belo Horizonte -> Vitória -> Rio de Janeiro ->
São Luís -> Teresina -> Fortaleza -> Natal -> João Pessoa -> Recife ->
Maceió -> Aracaju -> Salvador -> São Paulo
Distância total: 524.67
```

---

## 🔧 Personalização

### Adicionar Mais Cidades
Edite o arquivo `cidades.csv` e adicione linhas no formato:
```
NomeDaCidade,coordenadaX,coordenadaY
```

### Alterar Operadores Genéticos
- **Mutação**: Modifique o método `mutacao()` para implementar outras estratégias (inversão, inserção, etc.)
- **Cruzamento**: Experimente outros operadores como OX (Order Crossover) ou CX (Cycle Crossover)
- **Seleção**: Implemente torneio ou ranking em vez de roleta

### Melhorar Performance
- Implementar cache de fitness (evitar recalcular distâncias)
- Paralelizar avaliação de fitness
- Adicionar busca local (2-opt, 3-opt) após cruzamento

---

## 📚 Conceitos Aplicados

### Algoritmos Genéticos
- **População**: Conjunto de soluções candidatas
- **Cromossomo**: Representação de uma solução (permutação de cidades)
- **Fitness**: Qualidade da solução (inverso da distância)
- **Seleção**: Escolha de pais para reprodução
- **Cruzamento**: Combinação de características dos pais
- **Mutação**: Pequenas alterações aleatórias
- **Elitismo**: Preservação das melhores soluções

### Problema do Caixeiro Viajante (TSP)
- **NP-Completo**: Não existe algoritmo eficiente para solução exata
- **Heurísticas**: Algoritmos genéticos são uma abordagem meta-heurística
- **Distância Euclidiana**: `d = √[(x₂-x₁)² + (y₂-y₁)²]`

---

## ⚠️ Limitações

- O algoritmo **não garante** a solução ótima global
- Resultados variam entre execuções devido à aleatoriedade
- Performance degrada com muitas cidades (>100)
- Pode convergir prematuramente para ótimos locais

---

## 🎓 Aprendizados

Este projeto demonstra:
1. Como adaptar algoritmos genéticos para problemas de permutação
2. Importância de operadores genéticos adequados ao problema
3. Trade-off entre diversidade e convergência
4. Aplicação prática de meta-heurísticas em problemas NP-Completos

---

## 📝 Licença

Projeto educacional desenvolvido para fins acadêmicos.

---

## 👥 Autores

Desenvolvido como material didático para ensino de Algoritmos Genéticos aplicados ao TSP.

---
[⬅ Voltar para a área](../README.md) · [🏠 Início](../../README.md)
