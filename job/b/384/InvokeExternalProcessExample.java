public class InvokeExternalProcessExample {
    public static void main(String[] args) throws Exception {
        Process process = new ProcessBuilder("java", "-version")
                .inheritIO() // show the output of the other program
                .start();
        System.out.println("Exit code: " + process.waitFor());
    }
}
