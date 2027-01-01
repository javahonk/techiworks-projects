public class Payments {

    sealed interface Payment permits Cash, Card { }
    record Cash(int given) implements Payment { }
    record Card(String last4) implements Payment { }

    record Voucher(String code) implements Payment { }

    public static void main(String[] args) {
        Payment payment = new Voucher("SPRING");
        System.out.println(payment);
    }
}
