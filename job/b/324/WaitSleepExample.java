public class WaitSleepExample {
    private static final Object lock = new Object();

    public static void main(String[] args) throws InterruptedException {
        Thread t1 = new Thread(() -> {
            synchronized (lock) {
                try {
                    System.out.println("Thread 1 waiting");
                    lock.wait();
                    System.out.println("Thread 1 resumed");
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        });

        Thread t2 = new Thread(() -> {
            synchronized (lock) {
                try {
                    System.out.println("Thread 2 sleeping");
                    Thread.sleep(2000);
                    System.out.println("Thread 2 awake");
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                lock.notify();
            }
        });

        t1.start();
        Thread.sleep(1000); // Ensuring Thread 1 starts and waits
        t2.start();
    }
}
