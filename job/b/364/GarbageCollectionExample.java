public class GarbageCollectionExample {
    public static void main(String[] args) {
        GarbageCollectionExample obj = new GarbageCollectionExample();
        obj = null; // Making the object eligible for GC
        System.gc(); // Requesting JVM to run GC
    }

    @Override
    protected void finalize() throws Throwable {
        System.out.println("Garbage collected!");
    }
}
