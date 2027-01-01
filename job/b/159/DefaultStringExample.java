public class DefaultStringExample {
    // Member variable
    String str;

    public void display() {
        System.out.println("Default value of String: " + str);
    }

    public static void main(String[] args) {
        DefaultStringExample example = new DefaultStringExample();
        example.display(); // Output: Default value of String: null
    }
}
