class ModifiersExample {
    private int privateVar = 1;
    protected int protectedVar = 2;
    public int publicVar = 3;

    public void display() {
        System.out.println("Private: " + privateVar);
        System.out.println("Protected: " + protectedVar);
        System.out.println("Public: " + publicVar);
    }
}

class SubExample extends ModifiersExample {
    public void displaySub() {
        // System.out.println("Private: " + privateVar); // Error: privateVar is not accessible
        System.out.println("Protected: " + protectedVar);
        System.out.println("Public: " + publicVar);
    }
}

public class Main {
    public static void main(String[] args) {
        ModifiersExample example = new ModifiersExample();
        example.display();

        SubExample subExample = new SubExample();
        subExample.displaySub();
    }
}
