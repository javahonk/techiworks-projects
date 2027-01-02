package com.example;

import quickfix.*;
import quickfix.field.*;
import quickfix.fix44.NewOrderSingle;
import java.time.LocalDateTime;

public class HeaderOrder {
    static DataDictionary dictionary;

    static void read(String name, String text) {
        try {
            Message m = new Message();
            m.fromString(text, dictionary, new ValidationSettings(), true);
            System.out.println(name + ": ok, type " + m.getHeader().getString(MsgType.FIELD));
        } catch (Exception e) {
            System.out.println(name + ": " + e.getClass().getName() + ": "
                    + e.getMessage().replace('\u0001', '|'));
        }
    }

    static void check(String name, String text) {
        try {
            Message m = new Message();
            m.fromString(text, dictionary, new ValidationSettings(), true);
            dictionary.validate(m, new ValidationSettings());
            System.out.println(name + ": valid");
        } catch (Exception e) {
            System.out.println(name + ": " + e.getClass().getName() + ": " + e.getMessage().replace('\u0001', '|'));
        }
    }

    public static void main(String[] args) throws Exception {
        dictionary = new DataDictionary("FIX44.xml");

        // wrong: MsgType goes into the body
        Message wrong = new Message();
        wrong.setField(new MsgType("D"));
        wrong.setField(new ClOrdID("A-1001"));
        wrong.setField(new Symbol("ACME"));
        String a = wrong.toString();
        System.out.println("wrong: " + a.replace('\u0001', '|'));
        read("wrong", a);

        // wrong too: BeginString is there, MsgType is still in the body
        Message half = new quickfix.fix44.Message();
        half.setField(new MsgType("D"));
        half.setField(new ClOrdID("A-1001"));
        half.setField(new Symbol("ACME"));
        String h = half.toString();
        System.out.println("half:  " + h.replace('\u0001', '|'));
        read("half", h);

        // right: the three fields belong to the header
        Message right = new Message();
        right.getHeader().setField(new BeginString("FIX.4.4"));
        right.getHeader().setField(new MsgType("D"));
        right.setField(new ClOrdID("A-1001"));
        right.setField(new Symbol("ACME"));
        String b = right.toString();
        System.out.println("right: " + b.replace('\u0001', '|'));
        read("right", b);

        // best: the class for this message
        NewOrderSingle order = new NewOrderSingle(new ClOrdID("A-1001"), new Side(Side.BUY),
                new TransactTime(LocalDateTime.of(2027, 1, 4, 14, 30)), new OrdType(OrdType.MARKET));
        order.set(new Symbol("ACME"));
        order.set(new OrderQty(100));
        String c = order.toString();
        System.out.println("class: " + c.replace('\u0001', '|'));
        read("class", c);
        check("class, all rules", c);

        // a text from somebody else
        read("log time in front", "14:30:00 " + b);
        read("space in front", " " + b);
        read("35 before 9", swap(b));
        read("49 before 35", b.replaceFirst("35=D\u0001", "49=SHOP\u000135=D\u0001"));
        String late = sum("8=FIX.4.4|9=0|35=D|11=A-1001|49=SHOP|55=ACME|");
        read("49 after 11", late);
        check("49 after 11, all rules", late);
    }

    static String swap(String s) {
        String[] f = s.split("\u0001");
        String t = f[1]; f[1] = f[2]; f[2] = t;
        return String.join("\u0001", f) + "\u0001";
    }

    /** Counts length and checksum for a text with | */
    static String sum(String s) {
        String t = s.replace('|', '\u0001');
        int from = t.indexOf("35=");
        t = t.substring(0, t.indexOf("9=")) + "9=" + (t.length() - from) + "\u0001" + t.substring(from);
        int n = 0;
        for (char ch : t.toCharArray()) n += ch;
        return t + "10=" + String.format("%03d", n % 256) + "\u0001";
    }
}
