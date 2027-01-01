public class ObjectLockExample {
    private final Object lock = new Object();

    public void synchronizedMethod() {
        synchronized (lock) {
            System.out.println("Synchronized block");
        }
    }

    public static void main(String[] args) {
        ObjectLockExample example = new ObjectLockExample();
        example.synchronizedMethod();
    }
}
