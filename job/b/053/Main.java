interface Greeting {
    void greet();
}

abstract class Farewell {
    abstract void sayGoodbye();
}

public class Main {
    public static void main(String[] args) {
        Greeting greeting = new Greeting() {
            public void greet() {
                System.out.println("Hello!");
            }
        };
        greeting.greet(); // Output: Hello!

        Farewell farewell = new Farewell() {
            void sayGoodbye() {
                System.out.println("Goodbye!");
            }
        };
        farewell.sayGoodbye(); // Output: Goodbye!
    }
}
