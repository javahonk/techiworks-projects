public class LocalInnerClassExample {
    public void display() {
        final int localVar = 10; // Must be final or effectively final

        class Inner {
            public void print() {
                System.out.println("Local variable: " + localVar);
            }
        }

        Inner inner = new Inner();
        inner.print();
    }

    public static void main(String[] args) {
        LocalInnerClassExample example = new LocalInnerClassExample();
        example.display();
    }
}
