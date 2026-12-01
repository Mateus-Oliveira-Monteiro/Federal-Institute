package br.edu.ifsuldeminas.mch.sd.protobuf;

import br.edu.ifsuldeminas.mch.sd.pojos.Person;
import io.protostuff.LinkedBuffer;
import io.protostuff.ProtostuffIOUtil;
import io.protostuff.Schema;
import io.protostuff.runtime.RuntimeSchema;

import java.io.FileOutputStream;

public class Writer {
    public static void write(Person person, String filename) {
        // Gera o schema em tempo de execução usando o POJO
        Schema<Person> schema = RuntimeSchema.getSchema(Person.class);
        LinkedBuffer buffer = LinkedBuffer.allocate(512);

        try (FileOutputStream fos = new FileOutputStream(filename)) {
            // Serializa o objeto usando o formato Protobuf
            ProtostuffIOUtil.writeTo(fos, person, schema, buffer);
            System.out.println("Objeto serializado com sucesso via Protobuf (Protostuff).");
        } catch (Exception e) {
            System.out.println("Objeto não pode ser serializado via Protobuf.");
            e.printStackTrace();
        } finally {
            buffer.clear();
        }
    }
}
