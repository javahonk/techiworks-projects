public class PrivateVariableExample {
    // Private variable
    private int privateVar = 10;

    public void display() {
        System.out.println("Private variable: " + privateVar);
    }

    public static void main(String[] args) {
        PrivateVariableExample example = new PrivateVariableExample();
        example.display();
        // System.out.println(example.privateVar); // This would cause a compilation error
    }
}
