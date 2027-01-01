public class OuterClass {
    public void method() {
        // Local inner class
        final class LocalInnerClass {
            void display() {
                System.out.println("Local inner class");
            }
        }

        LocalInnerClass localInner = new LocalInnerClass();
        localInner.display();
    }

    public static void main(String[] args) {
        OuterClass outer = new OuterClass();
        outer.method();
    }
}
