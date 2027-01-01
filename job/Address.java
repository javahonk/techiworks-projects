public class Address {

    static class City { String name; }
    static class Customer { City city; }
    static class Order { Customer customer = new Customer(); }

    public static void main(String[] args) {
        Order order = new Order();
        System.out.println(order.customer.city.name.length());
    }
}
