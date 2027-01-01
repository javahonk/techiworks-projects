public class GCMethodExample {
    public static void main(String[] args) {
        new GCMethodExample();
        System.gc(); // Suggesting JVM to run GC
        System.out.println("Garbage collection requested.");
    }
}
