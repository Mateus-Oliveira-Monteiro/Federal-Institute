package br.edu.ifsuldeminas.mch.sd.messagepack;

import br.edu.ifsuldeminas.mch.sd.pojos.Person;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.msgpack.jackson.dataformat.MessagePackFactory;

import java.io.File;
import java.io.FileInputStream;

public class Reader {
    public static Person read(String filename) {
        ObjectMapper objectMapper = new ObjectMapper(new MessagePackFactory());
        try (FileInputStream fis = new FileInputStream(new File(filename))) {
            return objectMapper.readValue(fis, Person.class);
        } catch (Exception e) {
            System.out.println("Objeto não pode ser desserializado via MessagePack.");
            e.printStackTrace();
            return null;
        }
    }
}
