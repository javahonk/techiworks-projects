public class OuterClass {
    private class PrivateInnerClass {
        void display() {
            System.out.println("Private inner class");
        }
    }

    protected class ProtectedInnerClass {
        void display() {
            System.out.println("Protected inner class");
        }
    }

    public class PublicInnerClass {
        void display() {
            System.out.println("Public inner class");
        }
    }

    static class StaticInnerClass {
        void display() {
            System.out.println("Static inner class");
        }
    }

    public void createInnerClasses() {
        PrivateInnerClass privateInner = new PrivateInnerClass();
        privateInner.display();

        ProtectedInnerClass protectedInner = new ProtectedInnerClass();
        protectedInner.display();

        PublicInnerClass publicInner = new PublicInnerClass();
        publicInner.display();
    }

    public static void main(String[] args) {
        OuterClass outer = new OuterClass();
        outer.createInnerClasses();

        StaticInnerClass staticInner = new StaticInnerClass();
        staticInner.display();
    }
}
