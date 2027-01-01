import java.rmi.Naming;

public class RMIClient {
    public static void main(String[] args) {
        try {
            ExampleRMIInterface example = (ExampleRMIInterface) Naming.lookup("//localhost/ExampleRMI");
            System.out.println("RMI Client: " + example.sayHello());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
