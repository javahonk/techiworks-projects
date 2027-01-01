class Base {
    static void display() {
        System.out.println("Static method in Base");
    }
}

class Derived extends Base {
    static void display() {
        System.out.println("Static method in Derived");
    }
}

public class Main {
    public static void main(String[] args) {
        Base base = new Derived();
        base.display(); // Calls Base's display method
    }
}
