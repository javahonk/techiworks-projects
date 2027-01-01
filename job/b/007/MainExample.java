public class MainExample {
    public static void main(String[] args) {
        System.out.println("Main method with String[] args");
        main(5);
        main("Hello");
    }

    public static void main(int number) {
        System.out.println("Main method with int argument: " + number);
    }

    public static void main(String message) {
        System.out.println("Main method with String argument: " + message);
    }
}
