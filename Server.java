import java.rmi.Naming;
import java.rmi.registry.LocateRegistry;

public class Server {
    public static void main(String[] args) {
        try {
            Calculator calc = new CalculatorImpl();

            // Try to start RMI registry on port 1099 if not already running
            try {
                LocateRegistry.createRegistry(1099);
                System.out.println("RMI registry started on port 1099.");
            } catch (Exception e) {
                System.out.println("RMI registry already running or could not be started: " + e.getMessage());
            }

            // Bind the remote object with a name
            Naming.rebind("CalculatorService", calc);
            System.out.println("CalculatorService bound and ready.");
        } catch (Exception e) {
            System.err.println("Server exception:");
            e.printStackTrace();
        }
    }
}
