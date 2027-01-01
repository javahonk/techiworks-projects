public class DaemonThreadCreationExample extends Thread {
    @Override
    public void run() {
        if (Thread.currentThread().isDaemon()) {
            System.out.println("Daemon thread running");
        } else {
            System.out.println("User thread running");
        }
    }

    public static void main(String[] args) {
        DaemonThreadCreationExample daemonThread = new DaemonThreadCreationExample();
        DaemonThreadCreationExample userThread = new DaemonThreadCreationExample();

        daemonThread.setDaemon(true);

        daemonThread.start();
        userThread.start();
    }
}
