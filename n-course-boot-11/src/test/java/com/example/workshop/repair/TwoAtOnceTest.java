package com.example.workshop.repair;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class TwoAtOnceTest {

    @Autowired
    RepairService service;

    @Test
    void onlyOneOfTwoMechanicsWins() throws Exception {
        long id = service.receive(
                new NewRepair("Cargo bike", "Flat tyre", "Ann Miller", "555 0101")).id();
        Callable<String> start = () -> {
            try {
                service.moveTo(id, new NewState(RepairState.IN_WORK, 0L));
                return "done";
            } catch (RuntimeException e) {
                return "refused";
            }
        };

        List<String> results = new ArrayList<>();
        try (var pool = Executors.newFixedThreadPool(2)) {
            for (var result : pool.invokeAll(List.of(start, start))) {
                results.add(result.get());
            }
        }

        assertThat(results).containsExactlyInAnyOrder("done", "refused");
    }
}
