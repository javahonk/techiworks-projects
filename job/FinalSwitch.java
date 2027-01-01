public class FinalSwitch {

    sealed interface Payment permits Cash, Card { }
    record Cash(int given) implements Payment { }
    record Card(String last4) implements Payment { }

    static String text(Payment payment) {
        return switch (payment) {
            case Cash cash when cash.given() == 0 -> "nothing to pay";
            case Cash cash -> "cash " + cash.given();
            case Card card -> "card " + card.last4();
        };
    }

    public static void main(String[] args) {
        System.out.println(text(new Cash(0)));
        System.out.println(text(new Card("4242")));
    }
}
