public class OuterClass {
    interface NestedInterface {
        void display();
    }

    class InnerClass implements NestedInterface {
        public void display() {
            System.out.println("Nested Interface Method Implemented.");
        }
    }

    public static void main(String[] args) {
        OuterClass outer = new OuterClass();
        OuterClass.InnerClass inner = outer.new InnerClass();
        inner.display();
    }
}
