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
        Example example = new Example(42);
        System.out.println("Value: " + example.getValue());
    }
}
