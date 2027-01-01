import java.util.Locale;
import java.util.ResourceBundle;

public class LoadLocaleExample {
    public static void main(String[] args) {
        Locale locale = Locale.of("fr", "FR");
        ResourceBundle bundle = ResourceBundle.getBundle("MessagesBundle", locale);

        System.out.println("Message in French: " + bundle.getString("greeting"));
    }
}
