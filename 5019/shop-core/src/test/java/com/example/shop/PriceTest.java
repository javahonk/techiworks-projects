package com.example.shop;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;
import org.junit.jupiter.api.Test;

class PriceTest {
    @Test
    void addsTheTax() {
        assertEquals(new BigDecimal("11.90"), Price.withTax(new BigDecimal("10.00"), 19));
    }

    @Test
    void refusesNegativePercent() {
        assertThrows(IllegalArgumentException.class,
                () -> Price.withTax(BigDecimal.ONE, -1));
    }
}
