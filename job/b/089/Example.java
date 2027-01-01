public class Example {
    // Final modifier is not allowed here
    // public final Example() {
    //     System.out.println("Constructor");
    // }

    public Example() {
        System.out.println("Constructor");
    }

    public static void main(String[] args) {
        new Example(); // Output: Constructor
    }
}
