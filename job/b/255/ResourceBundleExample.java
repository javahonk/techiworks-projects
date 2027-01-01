import java.util.Locale;
import java.util.ResourceBundle;

public class ResourceBundleExample {
    public static void main(String[] args) {
        // Create a Locale object for US English
        Locale locale = Locale.of("en", "US");
        
        // Load the resource bundle for the specified locale
        ResourceBundle bundle = ResourceBundle.getBundle("MessagesBundle", locale);
        
        // Retrieve and print the value for the key "greeting"
        String greeting = bundle.getString("greeting");
        System.out.println(greeting);
    }
}
