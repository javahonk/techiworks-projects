public class LoadByName {
    static void load(String name) {
        try {
            Class<?> type = Class.forName(name);
            Object o = type.getDeclaredConstructor().newInstance();
            System.out.println("loaded: " + type.getSimpleName() + " " + o);
        } catch (ReflectiveOperationException e) {
            System.out.println(e);
        }
    }

    public static void main(String[] args) {
        load("java.util.ArrayList");
        load("com.example.MyClass");
    }
}
