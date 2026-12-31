package com.example.workshop.repair;

import static org.assertj.core.api.Assertions.assertThat;

import java.math.BigDecimal;
import java.time.Instant;
import org.junit.jupiter.api.Test;

class RepairTest {

    private final Repair repair = new Repair(
            new NewRepair("Cargo bike", "Flat tyre", "Ann Miller", "555 0101"), Instant.EPOCH);

    @Test
    void addsUpTheLines() {
        repair.addLine(new NewLine("Inner tube", 2, new BigDecimal("7.90")));
        repair.addLine(new NewLine("Work, 20 minutes", 1, new BigDecimal("18.00")));

        assertThat(repair.total()).isEqualByComparingTo("33.80");
    }
}
