public class TwoObjects {
    static int count;

    synchronized void addWithMyLock() { count++; }          // each object has its own lock
    static synchronized void addWithClassLock() { count++; }

    static int run(Runnable first, Runnable second) throws InterruptedException {
        count = 0;
        Thread a = new Thread(() -> { for (int i = 0; i < 1_000_000; i++) first.run(); });
        Thread b = new Thread(() -> { for (int i = 0; i < 1_000_000; i++) second.run(); });
        a.start(); b.start();
        a.join(); b.join();
        return count;
    }

    public static void main(String[] args) throws InterruptedException {
        TwoObjects one = new TwoObjects(), two = new TwoObjects();
        System.out.println("two locks: " + run(one::addWithMyLock, two::addWithMyLock));
        System.out.println("one lock:  " + run(() -> addWithClassLock(), () -> addWithClassLock()));
    }
}
