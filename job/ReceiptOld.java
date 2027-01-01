import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.stream.Collectors;

public class ReceiptOld {

    enum Size { SMALL, LARGE }

    static final class Item {
        private final String name;
        private final int count;
        private final int cents;

        Item(String name, int count, int cents) {
            this.name = name;
            this.count = count;
            this.cents = cents;
        }

        String getName() { return name; }
        int getCount() { return count; }
        int getCents() { return cents; }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof Item)) return false;
            Item other = (Item) o;
            return count == other.count && cents == other.cents && name.equals(other.name);
        }

        @Override
        public int hashCode() { return Objects.hash(name, count, cents); }

        @Override
        public String toString() {
            return "Item[name=" + name + ", count=" + count + ", cents=" + cents + "]";
        }
    }

    interface Payment { }

    static final class Cash implements Payment {
        private final int given;
        Cash(int given) { this.given = given; }
        int getGiven() { return given; }
    }

    static final class Card implements Payment {
        private final String last4;
        Card(String last4) { this.last4 = last4; }
        String getLast4() { return last4; }
    }

    static int shipping(Size size) {
        int cents;
        switch (size) {
            case SMALL:
                cents = 390;
                break;
            case LARGE:
                cents = 690;
                break;
            default:
                throw new IllegalArgumentException("size: " + size);
        }
        return cents;
    }

    static String paid(Payment payment, int total) {
        if (payment instanceof Cash) {
            Cash cash = (Cash) payment;
            return "cash, change " + euro(cash.getGiven() - total);
        }
        if (payment instanceof Card) {
            Card card = (Card) payment;
            return "card ending " + card.getLast4();
        }
        throw new IllegalArgumentException("payment: " + payment);
    }

    static String euro(int cents) {
        return String.format(Locale.ROOT, "%.2f", cents / 100.0);
    }

    static String receipt(List<Item> items, Size size, Payment payment) {
        List<String> lines = items.stream()
                .map(i -> i.getCount() + " x " + i.getName() + "  " + euro(i.getCount() * i.getCents()))
                .collect(Collectors.toList());
        int total = items.stream().mapToInt(i -> i.getCount() * i.getCents()).sum() + shipping(size);
        return "REPAIR SHOP\n"
                + "-----------\n"
                + String.join("\n", lines) + "\n"
                + "Shipping  " + euro(shipping(size)) + "\n"
                + "Total     " + euro(total) + "\n"
                + "Paid by " + paid(payment, total) + "\n";
    }

    public static void main(String[] args) {
        List<Item> items = Arrays.asList(new Item("Bell", 2, 900), new Item("Chain", 1, 2450));
        System.out.print(receipt(items, Size.LARGE, new Card("4242")));
        System.out.print(receipt(items, Size.SMALL, new Cash(5000)));
    }
}
