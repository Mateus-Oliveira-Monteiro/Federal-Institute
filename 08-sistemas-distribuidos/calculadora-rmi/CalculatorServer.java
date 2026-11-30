import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class CalculatorServer {
    public static void main(String[] args) {
        try {
            // Create the implementation
            CalculatorImpl obj = new CalculatorImpl();
            
            // Create RMI registry on port 1099
            Registry registry = LocateRegistry.createRegistry(1099);
            
            // Bind the remote object to the RMI registry
            registry.rebind("CalculatorService", obj);
            
            System.out.println("Servidor RMI da Calculadora pronto e aguardando conexões.");
            
        } catch (Exception e) {
            System.err.println("Exceção no servidor da Calculadora: " + e.toString());
            e.printStackTrace();
        }
    }
}
