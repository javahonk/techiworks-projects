public class ExceptionHierarchyExample {
    public static void main(String[] args) {
        try {
            throw new RuntimeException("Runtime exception");
        } catch (RuntimeException e) {
            System.out.println("Caught RuntimeException: " + e);
        } catch (Exception e) {
            System.out.println("Caught Exception: " + e);
        } catch (Throwable e) {
            System.out.println("Caught Throwable: " + e);
        }
    }
}
