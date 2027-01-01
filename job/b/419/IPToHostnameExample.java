import java.net.InetAddress;

public class IPToHostnameExample {
    public static void main(String[] args) {
        try {
            InetAddress inetAddress = InetAddress.getByName("192.18.97.39");
            System.out.println("Hostname: " + inetAddress.getHostName());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
