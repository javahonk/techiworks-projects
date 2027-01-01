import java.io.*;

public class FilterExample {
    public static void main(String[] args) {
        try (BufferedReader br = new BufferedReader(new FileReader("example.txt"));
             PrintWriter pw = new PrintWriter(new BufferedWriter(new FileWriter("output.txt")))) {
            String line;
            while ((line = br.readLine()) != null) {
                pw.println(line.toUpperCase());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
