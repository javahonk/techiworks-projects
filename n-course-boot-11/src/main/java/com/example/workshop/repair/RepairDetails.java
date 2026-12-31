package com.example.workshop.repair;

import java.math.BigDecimal;
import java.util.List;

public record RepairDetails(RepairView repair, List<Line> lines, BigDecimal total) {

    public record Line(String text, int quantity, BigDecimal price, BigDecimal sum) { }

    static RepairDetails of(Repair r) {
        List<Line> lines = r.getLines().stream()
                .map(l -> new Line(l.getText(), l.getQuantity(), l.getPrice(), l.sum()))
                .toList();
        return new RepairDetails(RepairView.of(r), lines, r.total());
    }
}
