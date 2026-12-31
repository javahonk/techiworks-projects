package com.example.workshop.repair;

import static com.example.workshop.repair.RepairSearch.hasState;
import static com.example.workshop.repair.RepairSearch.mentions;
import static org.assertj.core.api.Assertions.assertThat;

import java.time.Instant;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

@DataJpaTest
class RepairRepositoryTest {

    @Autowired
    RepairRepository repairs;

    @BeforeEach
    void twoBikes() {
        save("Cargo bike", "Ann Miller");
        save("Red_city bike", "Tom Weber");
    }

    @Test
    void findsByBikeOrCustomer() {
        assertThat(repairs.findAll(mentions("CARGO"))).hasSize(1);
        assertThat(repairs.findAll(mentions("weber"))).hasSize(1);
        assertThat(repairs.findAll(mentions(null))).hasSize(2);
    }

    @Test
    void aPercentSignIsAnOrdinaryLetter() {
        assertThat(repairs.findAll(mentions("%"))).isEmpty();
        assertThat(repairs.findAll(mentions("_"))).hasSize(1);
    }

    @Test
    void filtersByState() {
        assertThat(repairs.findAll(hasState(RepairState.READY))).isEmpty();
        assertThat(repairs.countByStateNot(RepairState.COLLECTED)).isEqualTo(2);
    }

    private void save(String bike, String customer) {
        repairs.save(new Repair(
                new NewRepair(bike, "Flat tyre", customer, "555 0101"), Instant.now()));
    }
}
