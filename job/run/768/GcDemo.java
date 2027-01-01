public class GcDemo {
    static long usedMb() {
        Runtime r = Runtime.getRuntime();
        return (r.totalMemory() - r.freeMemory()) / (1024 * 1024);
    }

    public static void main(String[] args) {
        byte[] large = new byte[50 * 1024 * 1024];
        large = null;                       // nobody needs the 50 MB any more
        long before = usedMb();
        System.gc();
        System.out.println("50 MB gone: " + (before - usedMb() >= 50));
    }
}
