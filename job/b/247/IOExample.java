import java.io.*;

public class IOExample {
    public static void main(String[] args) {
        // Using InputStream/OutputStream for byte data
        try (FileInputStream fis = new FileInputStream("example.bin");
             FileOutputStream fos = new FileOutputStream("output.bin")) {
            int data;
            while ((data = fis.read()) != -1) {
                fos.write(data);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Using Reader/Writer for character data
        try (FileReader fr = new FileReader("example.txt");
             FileWriter fw = new FileWriter("output.txt")) {
            int data;
            while ((data = fr.read()) != -1) {
                fw.write(data);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
