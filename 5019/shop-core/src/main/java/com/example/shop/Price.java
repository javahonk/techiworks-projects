package com.example.shop;

import java.math.BigDecimal;
import java.math.RoundingMode;

public final class Price {
    private Price() {
    }

    public static BigDecimal withTax(BigDecimal net, int percent) {
        if (percent < 0) {
            throw new IllegalArgumentException("percent is negative: " + percent);
        }
        return net.multiply(BigDecimal.valueOf(100 + percent))
                .divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
    }
}
