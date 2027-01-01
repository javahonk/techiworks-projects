// Default access class
class DefaultAccessClass {
    void display() {
        System.out.println("Default access class");
    }
}

public class Main {
    public static void main(String[] args) {
        DefaultAccessClass obj = new DefaultAccessClass();
        obj.display(); // Accessible within the same package
    }
}
