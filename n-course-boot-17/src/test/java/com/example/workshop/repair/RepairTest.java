package com.example.workshop.repair;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.math.BigDecimal;
import java.time.Instant;
import org.junit.jupiter.api.Test;

class RepairTest {

    private final Repair repair = new Repair(
            new NewRepair("Cargo bike", "Flat tyre", "Ann Miller", "555 0101"), Instant.EPOCH);

    @Test
    void addsUpTheLines() {
        repair.moveTo(new NewState(RepairState.IN_WORK, 0L));
        repair.addLine(new NewLine("Inner tube", 2, new BigDecimal("7.90")));
        repair.addLine(new NewLine("Work, 20 minutes", 1, new BigDecimal("18.00")));

        assertThat(repair.total()).isEqualByComparingTo("33.80");
    }

    @Test
    void cannotSkipTheWork() {
        assertThatThrownBy(() -> repair.moveTo(new NewState(RepairState.READY, 0L)))
                .hasMessage("A repair cannot go from RECEIVED to READY");
    }

    @Test
    void refusesAnOldVersion() {
        assertThatThrownBy(() -> repair.moveTo(new NewState(RepairState.IN_WORK, 5L)))
                .hasMessageContaining("Load it again");
    }
}
