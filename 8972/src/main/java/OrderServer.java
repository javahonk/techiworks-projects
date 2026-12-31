import quickfix.*;
import quickfix.field.*;
import quickfix.fix44.ExecutionReport;
import quickfix.fix44.NewOrderSingle;

public class OrderServer extends MessageCracker implements Application {

    public static void main(String[] args) throws Exception {
        SessionSettings settings = new SessionSettings("server.cfg");
        SocketAcceptor acceptor = new SocketAcceptor(new OrderServer(),
                new FileStoreFactory(settings), settings,
                new SLF4JLogFactory(settings), new DefaultMessageFactory());
        Runtime.getRuntime().addShutdownHook(new Thread(acceptor::stop));
        acceptor.start();
        System.out.println("server is ready");
        Thread.currentThread().join();
    }

    @Override
    public void fromApp(Message message, SessionID id) throws FieldNotFound,
            IncorrectTagValue, UnsupportedMessageType {
        crack(message, id);
    }

    @Handler
    public void onOrder(NewOrderSingle order, SessionID id) throws FieldNotFound {
        System.out.println("order " + order.getClOrdID().getValue() + ": "
                + order.getOrderQty().getValue() + " " + order.getSymbol().getValue()
                + " at " + order.getPrice().getValue());

        ExecutionReport report = new ExecutionReport(
                new OrderID("B-1"), new ExecID("E-1"),
                new ExecType(ExecType.NEW), new OrdStatus(OrdStatus.NEW),
                order.getSide(), new LeavesQty(order.getOrderQty().getValue()),
                new CumQty(0), new AvgPx(0));
        report.set(order.getClOrdID());
        report.set(order.getSymbol());
        try {
            Session.sendToTarget(report, id);
        } catch (SessionNotFound e) {
            System.err.println("no session " + id);
        }
    }

    @Override public void onCreate(SessionID id) { }
    @Override public void onLogon(SessionID id) { System.out.println("logon " + id); }
    @Override public void onLogout(SessionID id) { System.out.println("logout " + id); }
    @Override public void toAdmin(Message m, SessionID id) { }
    @Override public void fromAdmin(Message m, SessionID id) { }
    @Override public void toApp(Message m, SessionID id) { }
}
