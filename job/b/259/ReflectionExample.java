import java.lang.reflect.Method;

public class ReflectionExample {
    public static void main(String[] args) {
        try {
            // Create an instance of the Sample class
            Class<?> clazz = Class.forName("Sample");
            Object sampleInstance = clazz.getDeclaredConstructor().newInstance();
            
            // Get the method named "sayHello"
            Method method = clazz.getMethod("sayHello");
            
            // Invoke the method on the sampleInstance object
            method.invoke(sampleInstance);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

class Sample {
    public void sayHello() {
        System.out.println("Hello, world!");
    }
}
