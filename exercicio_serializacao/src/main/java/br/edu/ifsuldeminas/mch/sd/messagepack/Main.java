package br.edu.ifsuldeminas.mch.sd.messagepack;

import br.edu.ifsuldeminas.mch.sd.pojos.Address;
import br.edu.ifsuldeminas.mch.sd.pojos.Person;

import java.util.Date;

public class Main {
    public static void main(String[] args) {
        Address address = new Address("Rua José", 20, "Por do Sol", "37.130-000", "Alfenas", "MG");
        Person emerson = new Person("Emerson Carvalho", "060.793.477-11", new Date(), address);

        String filename = "person.msgpack";

        System.out.println("--- MessagePack Serializer/Deserializer ---");
        // Serialização
        Writer.write(emerson, filename);

        // Desserialização
        Person recovered = Reader.read(filename);

        // Impressão dos dados
        if (recovered != null) {
            System.out.println("\nObjeto desserializado com sucesso:");
            System.out.println(recovered);
            System.out.println(recovered.getAddress());
        }
    }
}
