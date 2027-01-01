public class DefaultConstructorExample {
    int num;

    // No explicit constructor defined

    public void display() {
        System.out.println("Number: " + num);
    }

    public static void main(String[] args) {
        DefaultConstructorExample example = new DefaultConstructorExample();
        example.display(); // Output: Number: 0
    }
}
