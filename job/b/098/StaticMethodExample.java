public class StaticMethodExample {
    // Static method
    public static void displayMessage() {
        System.out.println("Static method called");
    }

    public static void main(String[] args) {
        StaticMethodExample.displayMessage(); // No need to create an instance
    }
}
