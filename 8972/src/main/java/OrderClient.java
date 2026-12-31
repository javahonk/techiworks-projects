import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import quickfix.*;
import quickfix.field.*;
import quickfix.fix44.ExecutionReport;
import quickfix.fix44.NewOrderSingle;

public class OrderClient extends MessageCracker implements Application {
    private final CountDownLatch loggedOn = new CountDownLatch(1);
    private final CountDownLatch answered = new CountDownLatch(1);

    public static void main(String[] args) throws Exception {
        OrderClient app = new OrderClient();
        SessionSettings settings = new SessionSettings("client.cfg");
        SocketInitiator initiator = new SocketInitiator(app,
                new FileStoreFactory(settings), settings,
                new SLF4JLogFactory(settings), new DefaultMessageFactory());
        initiator.start();
        try {
            if (!app.loggedOn.await(20, TimeUnit.SECONDS)) {
                System.out.println("no logon after 20 seconds, read the log");
                return;
            }
            NewOrderSingle order = new NewOrderSingle(new ClOrdID("A-1001"),
                    new Side(Side.BUY),
                    new TransactTime(LocalDateTime.now(ZoneOffset.UTC)),
                    new OrdType(OrdType.LIMIT));
            order.set(new Symbol("ACME"));
            order.set(new OrderQty(100));
            order.set(new Price(59.99));
            Session.sendToTarget(order, initiator.getSessions().get(0));
            app.answered.await(10, TimeUnit.SECONDS);
        } finally {
            initiator.stop();
        }
    }

    @Override
    public void fromApp(Message message, SessionID id) throws FieldNotFound,
            IncorrectTagValue, UnsupportedMessageType {
        crack(message, id);
    }

    @Handler
    public void onReport(ExecutionReport report, SessionID id) throws FieldNotFound {
        System.out.println("answer for " + report.getClOrdID().getValue()
                + ": status " + report.getOrdStatus().getValue()
                + ", broker number " + report.getOrderID().getValue());
        answered.countDown();
    }

    @Override public void onLogon(SessionID id) {
        System.out.println("logon " + id);
        loggedOn.countDown();
    }
    @Override public void onCreate(SessionID id) { }
    @Override public void onLogout(SessionID id) { System.out.println("logout " + id); }
    @Override public void toAdmin(Message m, SessionID id) { }
    @Override public void fromAdmin(Message m, SessionID id) { }
    @Override public void toApp(Message m, SessionID id) { }
}
