import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

public class AGtsp {

    ArrayList<Cidade> cidades = new ArrayList<>();
    private int tamPopulacao;
    private int tamCromossomo = 0;
    private int probMutacao;
    private int qtdeCruzamentos;
    private int numeroGeracoes;
    private ArrayList<ArrayList<Cidade>> populacao = new ArrayList<>();
    private ArrayList<Integer> roletaVirtual = new ArrayList<>();

    public AGtsp(int tamPopulacao, int probMutacao, int qtdeCruzamentos, int numeroGeracoes) {
        this.tamPopulacao = tamPopulacao;
        this.probMutacao = probMutacao;
        this.qtdeCruzamentos = qtdeCruzamentos;
        this.numeroGeracoes = numeroGeracoes;
    }

    public void executar() {
        criarPopulacao();

        System.out.println("=== População Inicial ===");
        int melhorInicial = obterMelhor();
        System.out.printf("Melhor da geração 0: Distância = %.2f\n", 1.0 / fitness(populacao.get(melhorInicial)));

        for (int i = 0; i < this.numeroGeracoes; i++) {
            operadoresGeneticos();

            // Mostrar progresso a cada 10 gerações
            if ((i + 1) % 10 == 0) {
                int melhorAtual = obterMelhor();
                System.out.printf("Geração %d: Melhor distância = %.2f\n", i + 1, 1.0 / fitness(populacao.get(melhorAtual)));
            }
        }

        int melhor = obterMelhor();
        System.out.println("\n=== Melhor solução encontrada ===");
        mostrarRota(populacao.get(melhor));
    }

    public void carregarCidades(String arquivo) {
        String linha;
        try (BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream(arquivo), "UTF-8"))) {
            while ((linha = br.readLine()) != null) {
                String[] dados = linha.split(",");
                String nome = dados[0].trim();
                double x = Double.parseDouble(dados[1]);
                double y = Double.parseDouble(dados[2]);
                Cidade cidade = new Cidade(nome, x, y);
                cidades.add(cidade); // você deve criar a lista cidades: ArrayList<Cidade>
                System.out.println("Carregada: " + cidade);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private ArrayList<Cidade> criarCromossomo() {
        ArrayList<Cidade> cromossomo = new ArrayList<>(this.cidades); 
        Collections.shuffle(cromossomo); // 
        return cromossomo;
    }

    private void criarPopulacao() {
        this.tamCromossomo = this.cidades.size();
        for (int i = 0; i < this.tamPopulacao; i++) {
            this.populacao.add(criarCromossomo());
        }
    }

    private void mostraPopulacao() {
        for (int i = 0; i < this.populacao.size(); i++) {
            ArrayList<Cidade> individuo = this.populacao.get(i);
            double fit = fitness(individuo);
            double distancia = 1.0 / fit;

            System.out.printf("Indivíduo %d - Fitness: %.6f - Distância: %.2f\n", i, fit, distancia);
        }
        System.out.println("-------------------------------");
    }

    private double calcularDistancia(Cidade a, Cidade b) {
        double dx = a.getX() - b.getX();
        double dy = a.getY() - b.getY();
        return Math.sqrt(dx * dx + dy * dy);
    }

    private double fitness(ArrayList<Cidade> cromossomo) {
        double distanciaTotal = 0;

        // Somar as distâncias entre cidades consecutivas na rota
        for (int i = 0; i < cromossomo.size() - 1; i++) {
            distanciaTotal += calcularDistancia(cromossomo.get(i), cromossomo.get(i + 1));
        }

        // Calcular a distancia da ultima cidade para a primeira (fechar o ciclo)
        distanciaTotal += calcularDistancia(cromossomo.get(cromossomo.size() - 1), cromossomo.get(0));

        // Quanto menor a distância, melhor, assim retornar o inverso.
        return (1.0 / distanciaTotal);
    }

    //------------------------------
    private void gerarRoleta() {
        this.roletaVirtual.clear();

        for (int i = 0; i < this.populacao.size(); i++) {
            double fit = fitness(this.populacao.get(i));
            int fatias = (int) (fit * 100000); // Multiplicar para ter valores inteiros adequados

            for (int j = 0; j < fatias; j++) {
                this.roletaVirtual.add(i);
            }
        }
    }


    private int roleta() {
        Random rand = new Random();
        if (this.roletaVirtual.isEmpty()) {
            return rand.nextInt(this.populacao.size());
        }
        int sorteado = rand.nextInt(this.roletaVirtual.size());
        return this.roletaVirtual.get(sorteado);
    }
//------------------------------

    public ArrayList<ArrayList<Cidade>> cruzamentoPMX(ArrayList<Cidade> pai1, ArrayList<Cidade> pai2) {
        int tamanho = pai1.size();
        Random rand = new Random();

        // Gerar dois pontos de corte distintos
        int corte1 = rand.nextInt(tamanho);
        int corte2 = rand.nextInt(tamanho);
        if (corte1 > corte2) {
            int temp = corte1;
            corte1 = corte2;
            corte2 = temp;
        }

        // Inicializar filhos com valores nulos
        ArrayList<Cidade> filho1 = new ArrayList<>(Collections.nCopies(tamanho, null));
        ArrayList<Cidade> filho2 = new ArrayList<>(Collections.nCopies(tamanho, null));

        // Copiar segmento entre os cortes
        for (int i = corte1; i <= corte2; i++) {
            filho1.set(i, pai2.get(i));
            filho2.set(i, pai1.get(i));
        }

        // Preencher o restante dos genes respeitando a permutação
        preencherPMX(filho1, pai1, pai2);
        preencherPMX(filho2, pai2, pai1);

        // Retornar os filhos
        ArrayList<ArrayList<Cidade>> filhos = new ArrayList<>();
        filhos.add(filho1);
        filhos.add(filho2);
        return filhos;
    }

    private void preencherPMX(ArrayList<Cidade> filho, ArrayList<Cidade> paiDeOrigem, ArrayList<Cidade> paiDoSegmento) {
        for (int i = 0; i < paiDeOrigem.size(); i++) {
            if (filho.get(i) == null) {
                Cidade geneAInserir = paiDeOrigem.get(i);
                while (filho.contains(geneAInserir)) {
                    int indexNoPaiSegmento = paiDoSegmento.indexOf(geneAInserir);
                    geneAInserir = paiDeOrigem.get(indexNoPaiSegmento);
                }
                filho.set(i, geneAInserir);
            }
        }
    }

    private void mutacao(ArrayList<Cidade> cromossomo) {
        Random rand = new Random();

        // Mutação por troca de duas posições (swap)
        if (rand.nextInt(100) < this.probMutacao) {
            int pos1 = rand.nextInt(cromossomo.size());
            int pos2 = rand.nextInt(cromossomo.size());

            // Trocar as cidades de posição
            Cidade temp = cromossomo.get(pos1);
            cromossomo.set(pos1, cromossomo.get(pos2));
            cromossomo.set(pos2, temp);
        }
    }

    private int obterMelhor() {
        int melhor = 0;
        double melhorFitness = fitness(this.populacao.get(0));

        for (int i = 1; i < this.populacao.size(); i++) {
            double fitAtual = fitness(this.populacao.get(i));
            if (fitAtual > melhorFitness) {
                melhorFitness = fitAtual;
                melhor = i;
            }
        }

        return melhor;
    }

    private int obterPior() {
        int pior = 0;
        double piorFitness = fitness(this.populacao.get(0));

        for (int i = 1; i < this.populacao.size(); i++) {
            double fitAtual = fitness(this.populacao.get(i));
            if (fitAtual < piorFitness) {
                piorFitness = fitAtual;
                pior = i;
            }
        }

        return pior;
    }

    private void novaPopulacao() {
        ArrayList<ArrayList<Cidade>> novaPopulacao = new ArrayList<>();

        // Elitismo: manter o melhor indivíduo
        int indiceMelhor = obterMelhor();
        novaPopulacao.add(new ArrayList<>(this.populacao.get(indiceMelhor)));

        // Gerar o restante da população através de cruzamento e mutação
        while (novaPopulacao.size() < this.tamPopulacao) {
            int pai1Idx = roleta();
            int pai2Idx = roleta();

            ArrayList<Cidade> pai1 = this.populacao.get(pai1Idx);
            ArrayList<Cidade> pai2 = this.populacao.get(pai2Idx);

            ArrayList<ArrayList<Cidade>> filhos = cruzamentoPMX(pai1, pai2);

            // Adicionar filhos à nova população
            for (ArrayList<Cidade> filho : filhos) {
                if (novaPopulacao.size() < this.tamPopulacao) {
                    mutacao(filho);
                    novaPopulacao.add(filho);
                }
            }
        }

        this.populacao = novaPopulacao;
    }

    private void operadoresGeneticos() {
        gerarRoleta();
        novaPopulacao();
    }

    private void mostrarRota(ArrayList<Cidade> rota) {
        System.out.print("Rota:\n");
        for (int i = 0; i < rota.size(); i++) {
            System.out.print(rota.get(i).getNome());
            if (i < rota.size() - 1) {
                System.out.print(" -> ");
            }
        }
        // Fechar o ciclo voltando à primeira cidade
        System.out.print(" -> " + rota.get(0).getNome());
        System.out.println();

        // Calcular e mostrar a distância total
        double distanciaTotal = 0;
        for (int i = 0; i < rota.size() - 1; i++) {
            distanciaTotal += calcularDistancia(rota.get(i), rota.get(i + 1));
        }
        distanciaTotal += calcularDistancia(rota.get(rota.size() - 1), rota.get(0));

        System.out.printf("Distância total: %.2f\n", distanciaTotal);
    }

    public static void main(String[] args) {
        AGtsp ag = new AGtsp(50, 5, 10, 100); // população, mutação, cruzamentos, gerações
        ag.carregarCidades("cidades.csv"); // caminho do arquivo CSV
        ag.executar();
    }

}
