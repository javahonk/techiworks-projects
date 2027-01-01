public class ConstructorExample {
    int num;

    // Constructor
    public ConstructorExample(int num) {
        this.num = num;
    }

    public void display() {
        System.out.println("Number: " + num);
    }

    public static void main(String[] args) {
        ConstructorExample example = new ConstructorExample(10);
        example.display(); // Output: Number: 10
    }
}
