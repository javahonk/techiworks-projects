import quickfix.field.*;
import quickfix.fix44.NewOrderSingle;

class NoCompile {
    void wrong(NewOrderSingle order) { order.set(new MsgType("D")); }
}
