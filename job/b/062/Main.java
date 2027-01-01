interface OuterInterface {
    void outerMethod();

    class InnerClass {
        void innerMethod() {
            System.out.println("Inner class method");
        }
    }
}

public class Main {
    public static void main(String[] args) {
        OuterInterface.InnerClass inner = new OuterInterface.InnerClass();
        inner.innerMethod(); // Output: Inner class method
    }
}
