public class LocalVariableExample {
    public void display() {
        int localVar;
        // System.out.println(localVar); // This would cause a compilation error
    }

    public static void main(String[] args) {
        LocalVariableExample example = new LocalVariableExample();
        example.display();
    }
}
