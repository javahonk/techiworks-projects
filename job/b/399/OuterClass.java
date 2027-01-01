public class OuterClass {
    private int outerField = 10;

    static class StaticNestedClass {
        public void display() {
            // Cannot access outerField directly
            // System.out.println("Outer field: " + outerField);
        }
    }

    class InnerClass {
        public void display() {
            System.out.println("Outer field: " + outerField);
        }
    }

    public static void main(String[] args) {
        OuterClass outer = new OuterClass();
        OuterClass.InnerClass inner = outer.new InnerClass();
        inner.display();

        StaticNestedClass nested = new StaticNestedClass();
        nested.display();
    }
}
