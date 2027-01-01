public class SmallBlock {
    private final Object lock = new Object();
    private int count;

    static void slow() {
        try { Thread.sleep(300); } catch (InterruptedException e) { }
    }

    synchronized void lockAll() { slow(); count++; }

    void lockLittle() {
        slow();
        synchronized (lock) { count++; }
    }

    static void time(String name, Runnable task) throws InterruptedException {
        long start = System.nanoTime();
        Thread a = new Thread(task), b = new Thread(task);
        a.start(); b.start();
        a.join(); b.join();
        long ms = (System.nanoTime() - start) / 1_000_000;
        System.out.println(name + ": about " + Math.round(ms / 100.0) * 100 + " ms");
    }

    public static void main(String[] args) throws InterruptedException {
        SmallBlock shop = new SmallBlock();
        time("whole method locked", shop::lockAll);
        time("only one line locked", shop::lockLittle);
    }
}
