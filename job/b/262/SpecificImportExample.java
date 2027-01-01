import java.net.Socket;

public class SpecificImportExample {
    public static void main(String[] args) {
        try {
            Socket socket = new Socket("www.example.com", 80);
            System.out.println("Socket created: " + socket);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
