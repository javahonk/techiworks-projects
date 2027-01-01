import java.lang.reflect.Method;

public class PrivateMethodAccess {
    public static void main(String[] args) {
        try {
            // Load the Sample class dynamically
            Class<?> clazz = Class.forName("Sample");
            
            // Create an instance of the Sample class
            Object instance = clazz.getDeclaredConstructor().newInstance();
            
            // Get the private method saySecret
            Method method = clazz.getDeclaredMethod("saySecret");
            
            // Make the private method accessible
            method.setAccessible(true);
            
            // Invoke the private method on the instance
            method.invoke(instance);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

class Sample {
    private void saySecret() {
        System.out.println("This is a secret method!");
    }
}
