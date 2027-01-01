public class WhoLoads {
    public static void main(String[] args) {
        ClassLoader loader = WhoLoads.class.getClassLoader();
        while (loader != null) {
            System.out.println(loader.getName());
            loader = loader.getParent();
        }
        System.out.println("String: " + String.class.getClassLoader());
    }
}
