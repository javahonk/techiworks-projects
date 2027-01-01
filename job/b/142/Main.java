// Public top-level class
class PublicClass {
    public void display() {
        System.out.println("Public top-level class");
    }
}

// Default (package-private) top-level class
class DefaultClass {
    void display() {
        System.out.println("Default top-level class");
    }
}

public class Main {
    public static void main(String[] args) {
        PublicClass publicObj = new PublicClass();
        publicObj.display();

        DefaultClass defaultObj = new DefaultClass();
        defaultObj.display();
    }
}
