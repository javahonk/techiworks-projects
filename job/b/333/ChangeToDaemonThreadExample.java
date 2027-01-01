public class ChangeToDaemonThreadExample extends Thread {
    @Override
    public void run() {
        System.out.println("Thread running");
    }

    public static void main(String[] args) {
        ChangeToDaemonThreadExample thread = new ChangeToDaemonThreadExample();
        thread.start();
        try {
            thread.setDaemon(true); // This will throw an exception
        } catch (IllegalThreadStateException e) {
            System.out.println("Cannot change to daemon thread after start");
        }
    }
}
