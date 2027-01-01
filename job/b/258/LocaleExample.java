import java.util.Locale;

public class LocaleExample {
    public static void main(String[] args) {
        // Create a Locale for French language in France
        Locale frenchLocale = Locale.of("fr", "FR");
        
        // Create a Locale for English language in the US
        Locale usLocale = Locale.of("en", "US");
        
        // Print the display name of the locales
        System.out.println("French Locale: " + frenchLocale.getDisplayName());
        System.out.println("US Locale: " + usLocale.getDisplayName());
    }
}
