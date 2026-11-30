package br.edu.ifsuldeminas.mch.sd.avro;

import br.edu.ifsuldeminas.mch.sd.pojos.Person;
import org.apache.avro.file.DataFileReader;
import org.apache.avro.io.DatumReader;
import org.apache.avro.reflect.ReflectDatumReader;

import java.io.File;

public class Reader {
    public static Person read(String filename) {
        File file = new File(filename);
        DatumReader<Person> reader = new ReflectDatumReader<>(Person.class);
        
        try (DataFileReader<Person> dataFileReader = new DataFileReader<>(file, reader)) {
            if (dataFileReader.hasNext()) {
                return dataFileReader.next();
            }
        } catch (Exception e) {
            System.out.println("Objeto não pode ser desserializado via Avro.");
            e.printStackTrace();
        }
        return null;
    }
}
