# Exercise: External Data Representation in Java

This project implements serialization and deserialization in Java with three modern technologies: **Protocol Buffers (Protobuf)**, **Apache Avro** and **MessagePack**. It reuses the `Person` and `Address` POJOs from the original tutorial for the tests.

## Technologies used
The assignment required keeping the POJOs unchanged, so the project uses each library's native/reflective approach. That avoids extra code-generation steps and keeps the business classes clean.

The libraries (dependencies) used in this project, configured in `pom.xml`, are:
- **Protobuf (via Protostuff)**: `protostuff-core` and `protostuff-runtime` (v1.8.0). Protostuff was chosen because it serializes Java POJOs directly into the Protobuf format using schemas generated at runtime. That meets the constraint of using the original POJOs without writing `.proto` files or generating code.
- **Apache Avro**: `avro` (v1.11.3). The reflection module (`ReflectData`) maps the POJO at runtime, so no schema file (`.avsc`) has to be written beforehand.
- **MessagePack**: `jackson-dataformat-msgpack` (v0.9.3) and `jackson-databind`. MessagePack integrates very well with Jackson (common in Java APIs), so it works with POJOs effortlessly.

## Short implementation and usage tutorial

### How to use and run
The project is built with **Maven** to manage the libraries easily.

**1. Requirements:**
- Java Development Kit (JDK) 11 or later.
- Apache Maven installed (or an IDE with it built in, such as Eclipse, IntelliJ or VS Code).

**2. Import and run in the IDE:**
- Open your IDE.
- Import an existing project (or "Open Project") and choose the `exercicio_serializacao` folder, where `pom.xml` lives.
- The IDE downloads the libraries automatically.
- To run each technology's test, run the `Main.java` class in each package:
  - `br.edu.ifsuldeminas.mch.sd.protobuf.Main`
  - `br.edu.ifsuldeminas.mch.sd.avro.Main`
  - `br.edu.ifsuldeminas.mch.sd.messagepack.Main`

Each `Main` class writes a binary file to the project root (`person.protobuf`, `person.avro`, `person.msgpack`), reads the data back from it and prints the results to the console.

---

## Questions and answers

### What are the pros and cons of each technology?
- **Protocol Buffers (Protobuf):**
  - *Pros*: very compact, with extremely fast reads and writes. Strongly typed with contract checking (backward compatible).
  - *Cons*: the official implementation requires defining `.proto` schemas and generating code up front, which makes the initial integration more costly. Google's generated code is also not a plain POJO (a problem avoided here by using *Protostuff*).
- **Apache Avro:**
  - *Pros*: schemas travel with the data files, which makes the data self-describing. That is vital for large files such as data lakes. Data can evolve without recompiling code, and reflection support is strong.
  - *Cons*: storing the schema in the files adds *overhead*. That makes Avro not the most compact option when sending a single record (as in isolated web requests), unless an external schema registry is used.
- **MessagePack:**
  - *Pros*: essentially a binary JSON that needs no schemas or contracts. It is very easy and flexible to implement from scratch, especially in dynamic languages or with Jackson.
  - *Cons*: it does not enforce strict structural typing or contracts in complex APIs, which makes schema auditing harder. In some cases it takes slightly more space because it stores key names.

### In which kinds of systems is each format usually used?
- **Protobuf**: widely used for internal microservice communication (especially with the **gRPC** framework), mobile apps where payloads must be tiny, and high-performance systems.
- **Apache Avro**: almost a standard in **Big Data** (Hadoop, Apache Spark) and in large-scale messaging and event streaming infrastructure (Apache Kafka).
- **MessagePack**: common in fast caches (such as **Redis**), simple IoT data exchange, and as a *drop-in replacement* when an application uses JSON but the developers want to save bandwidth without losing the flexibility of dynamic data.

### Which format produced the smallest file?
Structurally, **Protobuf** produces the smallest file because it uses varints (variable-length integers) and identifies fields only by numeric tags instead of string keys. MessagePack comes right after, since it includes the property/key names in binary or explicit types. Avro, when saving a record to disk with `DataFileWriter` as in this test, embeds the schema in the file header. That makes the file larger for a single object, but its compression rate wins for batches of thousands of instances of the same schema.

### Which format was the easiest to implement?
**MessagePack** was the easiest: integrating it with Jackson's *ObjectMapper* took practically the same code used to serialize regular JSON, with no complex classes, schemas or reflection workers.

### Which format seems best suited for modern distributed systems?
It depends on the type of communication, but overall **Protocol Buffers (Protobuf)** is considered the best fit for modern microservices. Its small size saves bandwidth, strong typing ensures different teams follow the same contract, and it underpins cutting-edge technologies such as *gRPC*. For asynchronous data streams (e.g. an event bus on Kafka), **Apache Avro** would be the winner.
