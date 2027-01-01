public class ExclusiveLockExample {
    private final Object lock = new Object();

    public void execute() {
        synchronized (lock) {
            System.out.println(Thread.currentThread().getName() + " has the lock");
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            System.out.println(Thread.currentThread().getName() + " is releasing the lock");
        }
    }

    public static void main(String[] args) {
        ExclusiveLockExample example = new ExclusiveLockExample();
        Runnable task = example::execute;

        Thread t1 = new Thread(task, "Thread 1");
        Thread t2 = new Thread(task, "Thread 2");

        t1.start();
        t2.start();
    }
}
