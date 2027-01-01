public class Example {
    // Blank final variable
    private final int value;

    // Constructor to initialize the blank final variable
    public Example(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }

    public static void main(String[] args) {
        Example example1 = new Example(42);
        Example example2 = new Example(100);
        System.out.println("Example1 Value: " + example1.getValue()); // Output: 42
        System.out.println("Example2 Value: " + example2.getValue()); // Output: 100
    }
}
