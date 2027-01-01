import java.util.ArrayList;
import java.util.List;

public final class Order {
    private final int number;
    private final List<String> items;

    public Order(int number, List<String> items) {
        this.number = number;
        this.items = List.copyOf(items);   // without the copy, the bell gets in
    }

    public int getNumber() { return number; }
    public List<String> getItems() { return items; }

    public static void main(String[] args) {
        List<String> items = new ArrayList<>(List.of("saddle"));
        Order order = new Order(17, items);
        items.add("bell");
        System.out.println("my list:   " + items);
        System.out.println("the order: " + order.getItems());
        try {
            order.getItems().add("lamp");
        } catch (UnsupportedOperationException e) {
            System.out.println("cannot be changed");
        }
    }
}
