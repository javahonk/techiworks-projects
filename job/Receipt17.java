import java.util.List;
import java.util.Locale;

public class Receipt17 {

    enum Size { SMALL, LARGE }

    record Item(String name, int count, int cents) { }

    sealed interface Payment permits Cash, Card { }
    record Cash(int given) implements Payment { }
    record Card(String last4) implements Payment { }

    static int shipping(Size size) {
        return switch (size) {
            case SMALL -> 390;
            case LARGE -> 690;
        };
    }

    static String paid(Payment payment, int total) {
        if (payment instanceof Cash cash) return "cash, change " + euro(cash.given() - total);
        if (payment instanceof Card card) return "card ending " + card.last4();
        throw new IllegalArgumentException("payment: " + payment);
    }

    static String euro(int cents) {
        return String.format(Locale.ROOT, "%.2f", cents / 100.0);
    }

    static String receipt(List<Item> items, Size size, Payment payment) {
        var lines = items.stream()
                .map(i -> i.count() + " x " + i.name() + "  " + euro(i.count() * i.cents()))
                .toList();
        int total = items.stream().mapToInt(i -> i.count() * i.cents()).sum() + shipping(size);
        return """
                REPAIR SHOP
                -----------
                %s
                Shipping  %s
                Total     %s
                Paid by %s
                """.formatted(String.join("\n", lines), euro(shipping(size)), euro(total), paid(payment, total));
    }

    public static void main(String[] args) {
        var items = List.of(new Item("Bell", 2, 900), new Item("Chain", 1, 2450));
        System.out.print(receipt(items, Size.LARGE, new Card("4242")));
        System.out.print(receipt(items, Size.SMALL, new Cash(5000)));
    }
}
