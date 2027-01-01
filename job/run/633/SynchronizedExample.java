public class SynchronizedExample {
    static int count;

    static synchronized void addWithLock() { count++; }

    static int twoThreads(Runnable step) throws InterruptedException {
        count = 0;
        Runnable work = () -> { for (int i = 0; i < 1_000_000; i++) step.run(); };
        Thread a = new Thread(work), b = new Thread(work);
        a.start(); b.start();
        a.join(); b.join();
        return count;
    }

    public static void main(String[] args) throws InterruptedException {
        System.out.println("without a lock: " + twoThreads(() -> count++));
        System.out.println("with a lock:    " + twoThreads(() -> addWithLock()));
    }
}
