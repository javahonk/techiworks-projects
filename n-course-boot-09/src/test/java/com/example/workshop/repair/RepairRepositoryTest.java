package com.example.workshop.repair;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.Instant;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

@DataJpaTest
class RepairRepositoryTest {

    @Autowired
    RepairRepository repairs;

    @Test
    void findsByState() {
        repairs.save(new Repair(
                new NewRepair("Cargo bike", "Flat tyre", "Ann Miller", "555 0101"), Instant.now()));

        assertThat(repairs.findByStateOrderById(RepairState.RECEIVED))
                .extracting(Repair::getBike).containsExactly("Cargo bike");
        assertThat(repairs.findByStateOrderById(RepairState.READY)).isEmpty();
        assertThat(repairs.countByStateNot(RepairState.COLLECTED)).isEqualTo(1);
    }
}
