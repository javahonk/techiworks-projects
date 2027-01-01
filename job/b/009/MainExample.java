public class MainExample {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("No command-line arguments provided.");
        } else {
            for (String arg : args) {
                System.out.println("Argument: " + arg);
            }
        }
    }
}
