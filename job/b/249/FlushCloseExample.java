import java.io.*;

public class FlushCloseExample {
    public static void main(String[] args) {
        try (FileWriter fw = new FileWriter("output.txt");
             BufferedWriter bw = new BufferedWriter(fw)) {
            bw.write("Hello, World!");
            bw.flush(); // Ensure data is written to the file
            // File will be closed automatically by try-with-resources
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
