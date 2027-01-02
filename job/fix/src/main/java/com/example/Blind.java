package com.example;

import quickfix.*;
import quickfix.field.*;

public class Blind {
    public static void main(String[] args) throws Exception {
        DataDictionary dictionary = new DataDictionary("FIX44.xml");
        String text = "8=FIX.4.4|9=23|11=A-1001|35=D|55=ACME|10=117|".replace('|', '\u0001');
        Message m = new Message();
        m.fromString(text, dictionary, new ValidationSettings(), false);
        System.out.println("symbol: " + m.getString(Symbol.FIELD));
        System.out.println("35 in the header: " + m.getHeader().isSetField(MsgType.FIELD));
        System.out.println("35 in the body: " + m.isSetField(MsgType.FIELD));
        System.out.println(m.toXML(dictionary, true));
    }
}
