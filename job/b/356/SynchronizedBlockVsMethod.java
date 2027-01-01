public class SynchronizedBlockVsMethod {
    private final Object lock = new Object();
    private int count = 0;

    // Synchronized method
    public synchronized void incrementMethod() {
        count++;
    }

    // Synchronized block
    public void incrementBlock() {
        synchronized (lock) {
            count++;
        }
    }

    public static void main(String[] args) {
        SynchronizedBlockVsMethod example = new SynchronizedBlockVsMethod();
        Thread t1 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                example.incrementBlock();
            }
        });
        Thread t2 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                example.incrementBlock();
            }
        });
        t1.start();
        t2.start();
        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("Count: " + example.count);
    }
}
