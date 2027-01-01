public class NotifyExample {
    private final Object lock = new Object();

    public void doWait() {
        synchronized (lock) {
            try {
                System.out.println(Thread.currentThread().getName() + " waiting");
                lock.wait();
                System.out.println(Thread.currentThread().getName() + " resumed");
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    public void doNotify() {
        synchronized (lock) {
            System.out.println("Notifying one thread");
            lock.notify();
        }
    }

    public void doNotifyAll() {
        synchronized (lock) {
            System.out.println("Notifying all threads");
            lock.notifyAll();
        }
    }

    public static void main(String[] args) {
        NotifyExample example = new NotifyExample();

        Thread t1 = new Thread(example::doWait, "Thread 1");
        Thread t2 = new Thread(example::doWait, "Thread 2");

        t1.start();
        t2.start();

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        new Thread(example::doNotify, "Notifier").start();
    }
}
