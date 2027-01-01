import java.lang.reflect.InvocationTargetException;

public class ClassLoadingExample {
    public static void main(String[] args) {
        try {
            Class<?> clazz = Class.forName("com.example.MyClass");
            Object instance = clazz.getDeclaredConstructor().newInstance();
            System.out.println(instance);
        } catch (ClassNotFoundException | InstantiationException | IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
            e.printStackTrace();
        }
    }
}
