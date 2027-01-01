public class ConstructorReturnExample {
    int num;

    // Constructor
    public ConstructorReturnExample(int num) {
        this.num = num;
    }

    public void display() {
        System.out.println("Number: " + num);
    }

    public static void main(String[] args) {
        ConstructorReturnExample example = new ConstructorReturnExample(10);
        example.display(); // Output: Number: 10
    }
}
