class Parent {
    protected void protectedMethod() {
        System.out.println("Protected method in Parent");
    }
}

class Child extends Parent {
    public void callProtectedMethod() {
        protectedMethod(); // Accessible in subclass
    }
}

public class Main {
    public static void main(String[] args) {
        Parent parent = new Parent();
        Child child = new Child();

        parent.protectedMethod(); // Accessible within the same package
        child.callProtectedMethod(); // Accessible in subclass
    }
}
