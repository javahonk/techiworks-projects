public class ObjectReferenceExample {
    // Instance variable
    String str;

    public void display() {
        System.out.println("Initial value of object reference: " + str);
    }

    public static void main(String[] args) {
        ObjectReferenceExample example = new ObjectReferenceExample();
        example.display(); // Output: Initial value of object reference: null
    }
}
