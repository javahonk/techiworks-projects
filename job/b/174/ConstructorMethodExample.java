public class ConstructorMethodExample {
    int num;

    // Constructor
    public ConstructorMethodExample(int num) {
        this.num = num;
    }

    // Method
    public void display() {
        System.out.println("Number: " + num);
    }

    public static void main(String[] args) {
        // Calling constructor
        ConstructorMethodExample example = new ConstructorMethodExample(10);
        
        // Calling method
        example.display(); // Output: Number: 10
    }
}
