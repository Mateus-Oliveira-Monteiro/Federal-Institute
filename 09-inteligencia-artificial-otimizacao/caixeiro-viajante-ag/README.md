# Genetic Algorithm for the Traveling Salesman Problem (TSP)

## 📋 Project description

This project implements a **Genetic Algorithm (GA)** to solve the **Traveling Salesman Problem (TSP)**: find the lowest-cost route (shortest total distance) that visits every city exactly once and returns to the starting city.

The algorithm was adapted from an original implementation for the knapsack problem, changing the chromosome representation and the genetic operators to work with permutations of cities.

---

## 🏗️ Project structure

The project has three main files:

### 1. **Cidade.java**
Represents a city in the TSP.

**Attributes:**
- `nome` (String): city name
- `x` (double): X coordinate
- `y` (double): Y coordinate

**Main methods:**
- `getNome()`: returns the city name
- `getX()`, `getY()`: return the coordinates
- `distanciaPara(Cidade outra)`: Euclidean distance to another city
- `equals()` and `hashCode()`: allow comparing cities
- `toString()`: text representation of the city

### 2. **AGtsp.java**
Implements the genetic algorithm for the TSP.

**Main attributes:**
- `cidades`: list of all cities to visit
- `populacao`: list of chromosomes (each one is a route)
- `tamPopulacao`: population size
- `probMutacao`: mutation probability (%)
- `qtdeCruzamentos`: number of crossovers per generation
- `numeroGeracoes`: number of generations to run

**Main methods:**
- `carregarCidades(String arquivo)`: reads the cities from the CSV file
- `criarCromossomo()`: creates a random permutation of cities
- `criarPopulacao()`: initializes the population with random chromosomes
- `fitness(ArrayList<Cidade> cromossomo)`: computes fitness (inverse of the total distance)
- `cruzamentoPMX()`: PMX crossover between two parents
- `mutacao()`: swap mutation
- `operadoresGeneticos()`: applies selection, crossover and mutation
- `executar()`: main loop of the genetic algorithm

### 3. **cidades.csv**
CSV file with Brazilian cities and their coordinates.

**Format:**
```
CityName,coordinateX,coordinateY
```

**Example:**
```
São Paulo,74,61
Rio de Janeiro,86,54
Belo Horizonte,82,64
```

---

## 🧬 How the genetic algorithm works

### 1. **Chromosome representation**
Each chromosome is a **permutation of cities**, representing a complete route that visits every city.

**Example:**
```
[São Paulo, Rio de Janeiro, Belo Horizonte, Brasília, ...]
```

### 2. **Fitness function**
Fitness is the **inverse of the route's total distance**:

```
fitness = 1 / total_distance
```

- **Shorter distance** → **higher fitness** → **better solution**
- The total distance includes the return to the starting city (closed cycle)

### 3. **Roulette-wheel selection**
Individuals are selected in proportion to their fitness:
- Individuals with better fitness are more likely to be chosen
- The virtual roulette holds multiple copies of each individual, proportional to its fitness

### 4. **PMX crossover (Partially Mapped Crossover)**
A permutation-specific technique that guarantees valid offspring:

**PMX example:**
```
Parents:
Parent1: [A B C H E F G D]
Parent2: [H G F E D C B A]

1. Pick two cut points (e.g. positions 2 to 5)
2. Copy the segment from Parent2 into Child1:
   Child1: [_ _ C H E F _ _]

3. Fill the rest with Parent1's genes, keeping it a permutation
   (no duplicates, using the mapping when needed)
   Child1: [A B C H E F G D]
```

### 5. **Swap mutation**
Randomly swaps two cities in the route:

```
Before: [A B C D E F]
After:  [A D C B E F]  (swapped B and D)
```

### 6. **Elitism**
The best individual of each generation is automatically kept in the next one.

### 7. **Evolution**
The algorithm runs for a fixed number of generations:
1. Create a random initial population
2. For each generation:
   - Evaluate the fitness of every individual
   - Build the selection roulette
   - Generate a new population through crossover and mutation
   - Apply elitism
3. Return the best solution found

---

## 🚀 How to run

### Prerequisites
- **Java JDK 8** or later
- `cidades.csv` in the same folder as the `.java` files

### Step 1: Compile
Open a terminal in the project folder and run:

```bash
javac AGtsp.java Cidade.java
```

### Step 2: Run the algorithm
```bash
java AGtsp
```

### Configurable parameters
In the `main()` method of `AGtsp`, you can tune the parameters:

```java
AGtsp ag = new AGtsp(
    50,   // Population size
    5,    // Mutation probability (5%)
    10,   // Number of crossovers
    100   // Number of generations
);
```

**Recommendations:**
- **Larger population** (100–200): more diversity, but slower
- **Low mutation** (2–10%): avoids premature convergence
- **More generations** (500–1000): better results, but more time

---

## 📊 Sample output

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

*(The program prints in Portuguese: "melhor distância" = best distance, "rota" = route.)*

---

## 🔧 Customization

### Add more cities
Edit `cidades.csv` and add lines in the format:
```
CityName,coordinateX,coordinateY
```

### Change the genetic operators
- **Mutation**: change `mutacao()` to implement other strategies (inversion, insertion, etc.)
- **Crossover**: try other operators such as OX (Order Crossover) or CX (Cycle Crossover)
- **Selection**: implement tournament or ranking instead of roulette

### Improve performance
- Cache fitness values (avoid recomputing distances)
- Parallelize fitness evaluation
- Add local search (2-opt, 3-opt) after crossover

---

## 📚 Concepts applied

### Genetic algorithms
- **Population**: set of candidate solutions
- **Chromosome**: representation of a solution (a permutation of cities)
- **Fitness**: solution quality (inverse of the distance)
- **Selection**: choosing parents for reproduction
- **Crossover**: combining the parents' traits
- **Mutation**: small random changes
- **Elitism**: keeping the best solutions

### Traveling Salesman Problem (TSP)
- **NP-hard**: no known efficient algorithm for the exact solution
- **Heuristics**: genetic algorithms are a metaheuristic approach
- **Euclidean distance**: `d = √[(x₂-x₁)² + (y₂-y₁)²]`

---

## ⚠️ Limitations

- The algorithm **does not guarantee** the global optimum
- Results vary between runs because of randomness
- Performance degrades with many cities (>100)
- It can converge prematurely to local optima

---

## 🎓 What I learned

This project shows:
1. How to adapt genetic algorithms to permutation problems
2. Why genetic operators must fit the problem
3. The trade-off between diversity and convergence
4. A practical application of metaheuristics to NP-hard problems

---

## 📝 License

Educational project developed for academic purposes.

---
[⬅ Back to area](../README.md) · [🏠 Home](../../README.md)
