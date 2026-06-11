package br.edu.ifsuldeminas.mch.sd.avro;

import br.edu.ifsuldeminas.mch.sd.pojos.Person;
import org.apache.avro.Schema;
import org.apache.avro.file.DataFileWriter;
import org.apache.avro.io.DatumWriter;
import org.apache.avro.reflect.ReflectData;
import org.apache.avro.reflect.ReflectDatumWriter;

import java.io.File;

public class Writer {
    public static void write(Person person, String filename) {
        // Gera o schema automaticamente usando Reflexão a partir do POJO
        Schema schema = ReflectData.get().getSchema(Person.class);
        
        File file = new File(filename);
        DatumWriter<Person> writer = new ReflectDatumWriter<>(Person.class);
        
        try (DataFileWriter<Person> dataFileWriter = new DataFileWriter<>(writer)) {
            dataFileWriter.create(schema, file);
            dataFileWriter.append(person);
            System.out.println("Objeto serializado com sucesso via Avro Reflection.");
        } catch (Exception e) {
            System.out.println("Objeto não pode ser serializado via Avro.");
            e.printStackTrace();
        }
    }
}
