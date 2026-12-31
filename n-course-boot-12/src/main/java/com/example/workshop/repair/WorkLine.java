package com.example.workshop.repair;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import java.math.BigDecimal;

@Entity
class WorkLine {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    private Repair repair;

    private String text;
    private int quantity;
    private BigDecimal price;

    protected WorkLine() { }

    WorkLine(Repair repair, NewLine wanted) {
        this.repair = repair;
        this.text = wanted.text();
        this.quantity = wanted.quantity();
        this.price = wanted.price().setScale(2);
    }

    BigDecimal sum() {
        return price.multiply(BigDecimal.valueOf(quantity));
    }

    String getText() { return text; }
    int getQuantity() { return quantity; }
    BigDecimal getPrice() { return price; }
}
