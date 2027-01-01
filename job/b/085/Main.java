// Public class
class PublicClass {
    public void display() {
        System.out.println("Public class method");
    }
}

// Default access class
class DefaultClass {
    void display() {
        System.out.println("Default class method");
    }
}

public class Main {
    public static void main(String[] args) {
        PublicClass pub = new PublicClass();
        pub.display(); // Accessible

        DefaultClass def = new DefaultClass();
        def.display(); // Accessible
    }
}
