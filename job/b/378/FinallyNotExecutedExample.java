public class FinallyNotExecutedExample {
    public static void main(String[] args) {
        try {
            System.exit(0); // JVM exits here, finally block will not be executed
        } finally {
            System.out.println("This will not be printed.");
        }
    }
}
