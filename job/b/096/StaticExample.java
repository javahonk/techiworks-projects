public class StaticExample {
    // Static variable
    static int staticVar;

    // Static block
    static {
        staticVar = 10;
        System.out.println("Static block executed. staticVar = " + staticVar);
    }

    public static void main(String[] args) {
        System.out.println("Main method executed. staticVar = " + staticVar);
    }
}
