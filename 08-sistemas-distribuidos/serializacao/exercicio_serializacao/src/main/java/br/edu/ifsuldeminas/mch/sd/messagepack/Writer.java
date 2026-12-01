package br.edu.ifsuldeminas.mch.sd.messagepack;

import br.edu.ifsuldeminas.mch.sd.pojos.Person;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.msgpack.jackson.dataformat.MessagePackFactory;

import java.io.File;
import java.io.FileOutputStream;

public class Writer {
    public static void write(Person person, String filename) {
        ObjectMapper objectMapper = new ObjectMapper(new MessagePackFactory());
        try (FileOutputStream fos = new FileOutputStream(new File(filename))) {
            byte[] bytes = objectMapper.writeValueAsBytes(person);
            fos.write(bytes);
            System.out.println("Objeto serializado com sucesso via MessagePack. Tamanho: " + bytes.length + " bytes.");
        } catch (Exception e) {
            System.out.println("Objeto não pode ser serializado via MessagePack.");
            e.printStackTrace();
        }
    }
}
