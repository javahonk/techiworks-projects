public class TwoKindsOfLock {
    static synchronized void forTheClass() { }
    synchronized void forOneObject() { }

    public static void main(String[] args) throws InterruptedException {
        Thread a = new Thread(() -> forTheClass());
        Thread b = new Thread(() -> new TwoKindsOfLock().forOneObject());
        synchronized (TwoKindsOfLock.class) {     // main holds the lock of the class
            a.start();
            b.start();
            Thread.sleep(300);
            System.out.println("static method:   " + a.getState());
            System.out.println("instance method: " + b.getState());
        }
    }
}
