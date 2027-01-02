package com.example;

import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.xpath.XPathFactory;
import java.io.StringReader;
import org.xml.sax.InputSource;
import quickfix.*;
import quickfix.field.*;

public class FixToXml {
    public static void main(String[] args) throws Exception {
        String line = args.length > 0 ? args[0] : sample();
        DataDictionary dictionary = new DataDictionary("FIX44.xml");

        Message message = new Message();
        message.fromString(line.replace('|', '\u0001'), dictionary, new ValidationSettings(), true);

        System.out.println("#### xml-numbers");
        System.out.println(message.toXML());
        System.out.println("#### xml-names");
        String xml = message.toXML(dictionary);
        System.out.println(xml);

        System.out.println("#### xml-nodict");
        Message blind = new Message();
        blind.fromString(line.replace('|', '\u0001'), null, new ValidationSettings(), true);
        System.out.println(blind.toXML());

        System.out.println("#### xml-read");
        DocumentBuilderFactory f = DocumentBuilderFactory.newInstance();
        f.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
        var doc = f.newDocumentBuilder().parse(new InputSource(new StringReader(xml)));
        var xp = XPathFactory.newInstance().newXPath();
        System.out.println("symbol = " + xp.evaluate("/message/body/field[@tag='55']", doc));
        System.out.println("price  = " + xp.evaluate("/message/body/field[@tag='44']", doc));
        System.out.println("second party = "
                + xp.evaluate("//groups[@tag='453']/group[2]/field[@tag='448']", doc));

        System.out.println("#### xml-methods");
        for (var m : Message.class.getMethods())
            if (m.getName().toLowerCase().contains("xml")) System.out.println(m.toGenericString());
    }

    static String sample() {
        quickfix.fix44.NewOrderSingle o = new quickfix.fix44.NewOrderSingle(new ClOrdID("A-1001"),
                new Side(Side.BUY), new TransactTime(java.time.LocalDateTime.of(2027, 1, 4, 14, 30)),
                new OrdType(OrdType.LIMIT));
        o.set(new Symbol("ACME"));
        o.set(new OrderQty(100));
        o.set(new Price(59.99));
        o.set(new Text("Smith & Sons <rush>"));
        o.getHeader().setField(new SenderCompID("SHOP"));
        o.getHeader().setField(new TargetCompID("BROKER"));
        for (String[] p : new String[][]{{"ann", "11"}, {"desk-7", "24"}}) {
            var g = new quickfix.fix44.NewOrderSingle.NoPartyIDs();
            g.set(new PartyID(p[0]));
            g.set(new PartyRole(Integer.parseInt(p[1])));
            o.addGroup(g);
        }
        String s = o.toString().replace('\u0001', '|');
        System.out.println("#### xml-text");
        System.out.println(s);
        return s;
    }
}
