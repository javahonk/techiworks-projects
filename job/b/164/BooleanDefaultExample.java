public class BooleanDefaultExample {
    // Instance variable
    boolean boolVar;

    public void display() {
        System.out.println("Default value of boolean: " + boolVar);
    }

    public static void main(String[] args) {
        BooleanDefaultExample example = new BooleanDefaultExample();
        example.display(); // Output: Default value of boolean: false
    }
}
