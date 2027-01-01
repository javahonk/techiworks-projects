public class StopFlag {
    static boolean plain = true;
    static volatile boolean safe = true;

    public static void main(String[] args) throws InterruptedException {
        Thread a = new Thread(() -> { while (plain) { } });
        Thread b = new Thread(() -> { while (safe) { } });
        a.setDaemon(true);                 // so that the program can end
        b.setDaemon(true);
        a.start(); b.start();
        Thread.sleep(1000);
        plain = false;
        safe = false;
        a.join(2000);
        b.join(2000);
        System.out.println("still running without volatile: " + a.isAlive());
        System.out.println("still running with volatile:    " + b.isAlive());
    }
}
