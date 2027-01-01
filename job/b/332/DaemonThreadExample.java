public class DaemonThreadExample extends Thread {
    @Override
    public void run() {
        if (Thread.currentThread().isDaemon()) {
            System.out.println("Daemon thread running");
        } else {
            System.out.println("User thread running");
        }
    }

    public static void main(String[] args) {
        DaemonThreadExample daemonThread = new DaemonThreadExample();
        DaemonThreadExample userThread = new DaemonThreadExample();

        daemonThread.setDaemon(true);
        daemonThread.start();
        userThread.start();
    }
}
