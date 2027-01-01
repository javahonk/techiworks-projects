import java.util.Locale;

public class LocaleExample {
    public static void main(String[] args) {
        Locale locale = Locale.of("en", "US");
        System.out.println("Locale: " + locale.getDisplayName());
    }
}
