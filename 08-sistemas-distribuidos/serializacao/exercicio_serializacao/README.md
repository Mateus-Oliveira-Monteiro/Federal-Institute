# Exercício: Representação Externa de Dados em Java

Este projeto implementa soluções de serialização e desserialização em Java utilizando três tecnologias modernas: **Protocol Buffers (Protobuf)**, **Apache Avro** e **MessagePack**. O projeto reutiliza as classes POJOs `Person` e `Address` apresentadas no tutorial original para os testes.

## Tecnologias Utilizadas
Para cumprir o requisito da atividade de utilizar os POJOs inalterados, o projeto faz uso de abordagens nativas/reflexivas das respectivas bibliotecas para evitar passos de compilação de código extra, preservando as classes de negócio limpas.

As bibliotecas (dependências) utilizadas neste projeto (configuradas no `pom.xml`) são:
- **Protobuf (via Protostuff)**: `protostuff-core` e `protostuff-runtime` (v1.8.0). O Protostuff foi escolhido pois permite serializar POJOs em Java diretamente no formato Protobuf através de esquemas gerados em tempo de execução, cumprindo perfeitamente a restrição de utilizar as classes POJOs originais sem precisar escrever arquivos `.proto` e gerar código.
- **Apache Avro**: `avro` (v1.11.3). Utilizou-se o módulo de Reflection (`ReflectData`) para mapear o POJO em tempo de execução, dispensando a escrita prévia de um arquivo de esquema (`.avsc`).
- **MessagePack**: `jackson-dataformat-msgpack` (v0.9.3) e `jackson-databind`. O MessagePack possui excelente integração com a biblioteca Jackson (bastante comum em APIs Java), permitindo o uso com POJOs sem esforço.

## Tutorial Curto de Implementação e Utilização

### Como Utilizar e Executar
O projeto foi construído utilizando **Maven** para o gerenciamento fácil das bibliotecas.

**1. Requisitos:**
- Java Development Kit (JDK) 11 ou superior.
- Apache Maven instalado no sistema (ou através do uso de IDEs como Eclipse, IntelliJ ou VS Code, que o possuem integrado).

**2. Importação e Execução na IDE:**
- Abra a sua IDE preferida.
- Selecione a opção para importar um projeto existente (ou "Abrir Projeto") e escolha o diretório `exercicio_serializacao` onde está o arquivo `pom.xml`.
- A IDE irá baixar as bibliotecas automaticamente.
- Para rodar os testes de cada tecnologia, execute a classe `Main.java` localizada em cada um dos pacotes:
  - `br.edu.ifsuldeminas.mch.sd.protobuf.Main`
  - `br.edu.ifsuldeminas.mch.sd.avro.Main`
  - `br.edu.ifsuldeminas.mch.sd.messagepack.Main`

Cada classe `Main` irá gerar um arquivo binário no diretório raiz do projeto (`person.protobuf`, `person.avro`, `person.msgpack`), recuperará os dados do arquivo gerado e imprimirá os resultados no console.

---

## Perguntas e Respostas

### Quais vantagens e desvantagens cada tecnologia apresenta?
- **Protocol Buffers (Protobuf):**
  - *Vantagens*: Muito compacto, leitura e gravação extremamente rápidas. Fortemente tipado com verificação de contrato (retrocompatível).
  - *Desvantagens*: A implementação oficial exige definição prévia de esquemas `.proto` e geração de código (o que torna a integração inicial mais custosa), e o código gerado pelo Google não é um POJO simples (problema evitado aqui usando *Protostuff*).
- **Apache Avro:**
  - *Vantagens*: Os esquemas acompanham os arquivos de dados (tornando os dados autodescritivos), o que é vital para arquivos grandes como data lakes. Permite evolução de dados sem precisar recompilar código. Forte suporte para reflexão (Reflection).
  - *Desvantagens*: Adiciona *overhead* (tamanho adicional) de armazenamento do esquema nos arquivos, o que não o torna a opção mais compacta ao enviar apenas 1 único registro (como em requisições web isoladas), a não ser que um registro externo de esquemas seja usado.
- **MessagePack:**
  - *Vantagens*: Funciona essencialmente como um JSON em formato binário, não requerendo esquemas ou contratos. É extremamente fácil e flexível para se implementar do zero (principalmente em linguagens dinâmicas ou usando Jackson).
  - *Desvantagens*: Não garante tipagem rígida estrutural e contrato em APIs complexas (dificulta auditorias de schema). Ocupa marginalmente mais espaço em alguns casos por guardar o nome de chaves.

### Em quais tipos de sistemas cada formato costuma ser utilizado?
- **Protobuf**: Altamente utilizado na comunicação interna de microsserviços (especialmente através do framework **gRPC**), aplicativos móveis onde o payload deve ser muito baixo, e sistemas de alta performance.
- **Apache Avro**: Quase que um padrão na indústria de **Big Data** (Hadoop, Apache Spark) e infraestrutura de mensageria em massa e streaming de eventos (Apache Kafka).
- **MessagePack**: Muito utilizado em caches rápidos (como **Redis**), trocas de dados simples em IoT, e como "Drop-in replacement" (substituto direto) quando a aplicação usa JSON mas os desenvolvedores desejam maior economia de largura de banda sem perder a flexibilidade de dados dinâmicos.

### Qual formato gerou o menor arquivo?
Historicamente e em nível estrutural, **Protobuf** gera o menor arquivo por utilizar Varints (inteiros de tamanhos variáveis) e referenciar os campos apenas por índices numéricos (tags), abandonando as chaves de string. MessagePack fica logo atrás (pois inclui nomes das propriedades/chaves em binário ou tipos explícitos). Avro, ao salvar um registro em disco como no nosso teste usando `DataFileWriter`, embutirá o esquema (schema) no cabeçalho do arquivo, tornando o seu tamanho final maior para 1 único objeto, mas sua taxa de compressão domina se fosse um lote de milhares de instâncias daquele esquema.

### Qual formato foi mais simples de implementar?
**MessagePack** foi o mais simples, pois a integração com o *Jackson ObjectMapper* requereu praticamente a mesma codificação utilizada para serializar um JSON clássico, sem envolver classes complexas, esquemas ou reflection workers.

### Qual formato parece mais adequado para Sistemas Distribuídos modernos?
Depende do tipo de comunicação do Sistema Distribuído, mas, no geral, o **Protocol Buffers (Protobuf)** é tido como o mais adequado para microsserviços modernos. Seu tamanho enxuto otimiza banda, ele é fortemente tipado garantindo que times distintos obedeçam a um mesmo contrato, e forma o pilar de tecnologias de ponta como o *gRPC*. Para data streams assíncronos (ex: barramento de eventos no Kafka), o **Apache Avro** seria o vencedor.
