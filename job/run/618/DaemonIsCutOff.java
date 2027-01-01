public class DaemonIsCutOff {
    public static void main(String[] args) throws InterruptedException {
        Thread helper = new Thread(() -> {
            try {
                System.out.println("helper works");
                Thread.sleep(5000);
            } catch (InterruptedException e) {
                System.out.println("interrupted");
            } finally {
                System.out.println("helper cleans up");
            }
        });
        helper.setDaemon(true);
        helper.start();
        Thread.sleep(500);
        System.out.println("main ends");
    }
}
