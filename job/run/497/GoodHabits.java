import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.stream.Stream;

public class GoodHabits {
    static class PriceListException extends RuntimeException {
        PriceListException(String message, Throwable cause) { super(message, cause); }
    }

    static long countPrices(Path file) {
        try (Stream<String> lines = Files.lines(file)) {   // closes the file by itself
            return lines.count();
        } catch (IOException e) {                          // exact type
            throw new PriceListException("no prices in " + file, e);   // cause goes along
        }
    }

    public static void main(String[] args) {
        try {
            System.out.println(countPrices(Path.of("prices.csv")));
        } catch (PriceListException e) {                   // one place that reacts
            System.out.println(e.getMessage());
            System.out.println("because of: " + e.getCause());
        }
    }
}
