public class StaticBlockExample {
    static int staticVar;

    // Static block
    static {
        staticVar = 100;
        System.out.println("Static block executed. staticVar = " + staticVar);
    }

    public static void main(String[] args) {
        System.out.println("Main method executed. staticVar = " + staticVar);
    }
}
