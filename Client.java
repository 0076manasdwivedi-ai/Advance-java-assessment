import java.rmi.Naming;

public class Client {
    public static void main(String[] args) {
        try {
            // Lookup the remote object from the registry
            Calculator calc = (Calculator) Naming.lookup("rmi://localhost/CalculatorService");

            int a = 10;
            int b = 20;
            System.out.println("add(" + a + "," + b + ") = " + calc.add(a, b));
            System.out.println("sub(" + a + "," + b + ") = " + calc.sub(a, b));
        } catch (Exception e) {
            System.err.println("Client exception:");
            e.printStackTrace();
        }
    }
}
