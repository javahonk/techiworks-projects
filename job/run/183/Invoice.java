public class Invoice {
    static int taxPercent = 19;      // shared by all invoices
    final int net;

    Invoice(int net) { this.net = net; }

    int total() { return net + net * taxPercent / 100; }

    public static void main(String[] args) {
        Invoice first = new Invoice(100), second = new Invoice(200);
        System.out.println(first.total() + " " + second.total());
        Invoice.taxPercent = 7;      // one change, both invoices differ
        System.out.println(first.total() + " " + second.total());
    }
}
