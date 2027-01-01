import java.io.IOException;

public class CheckedUncheckedExceptionExample {
    // Checked exception
    public static void readFile() throws IOException {
        throw new IOException("File not found");
    }

    // Unchecked exception
    public static void divideByZero() {
        int result = 10 / 0; // ArithmeticException
    }

    public static void main(String[] args) {
        try {
            readFile();
        } catch (IOException e) {
            System.out.println("Checked exception caught: " + e);
        }

        try {
            divideByZero();
        } catch (ArithmeticException e) {
            System.out.println("Unchecked exception caught: " + e);
        }
    }
}
