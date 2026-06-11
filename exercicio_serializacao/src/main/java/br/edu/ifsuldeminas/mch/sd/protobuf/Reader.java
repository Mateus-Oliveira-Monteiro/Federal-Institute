package br.edu.ifsuldeminas.mch.sd.protobuf;

import br.edu.ifsuldeminas.mch.sd.pojos.Person;
import io.protostuff.ProtostuffIOUtil;
import io.protostuff.Schema;
import io.protostuff.runtime.RuntimeSchema;

import java.io.FileInputStream;

public class Reader {
    public static Person read(String filename) {
        // Gera o schema em tempo de execução usando o POJO
        Schema<Person> schema = RuntimeSchema.getSchema(Person.class);
        
        // Cria um objeto vazio para ser populado
        Person person = schema.newMessage();

        try (FileInputStream fis = new FileInputStream(filename)) {
            // Popula o objeto vazio lendo o arquivo no formato Protobuf
            ProtostuffIOUtil.mergeFrom(fis, person, schema);
            return person;
        } catch (Exception e) {
            System.out.println("Objeto não pode ser desserializado via Protobuf.");
            e.printStackTrace();
            return null;
        }
    }
}
