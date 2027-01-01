public class StaticInitializerExample {
    static int value;

    // First static initializer
    static {
        value = 10;
        System.out.println("First static initializer. Value = " + value);
    }

    // Second static initializer
    static {
        value = 20;
        System.out.println("Second static initializer. Value = " + value);
    }

    public static void main(String[] args) {
        System.out.println("Main method executed. Final Value = " + value);
    }
}
