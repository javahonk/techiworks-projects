package com.example.workshop.repair;

import java.util.List;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
class RepairService {

    private static final Logger log = LoggerFactory.getLogger(RepairService.class);

    private final List<Repair> repairs = List.of(
            new Repair(1, "Red city bike", "Brake squeaks", RepairState.RECEIVED),
            new Repair(2, "Blue racing bike", "Chain jumps", RepairState.IN_WORK),
            new Repair(3, "Cargo bike", "Flat tyre", RepairState.READY));

    RepairService() {
        log.info("Repair service created with {} repairs", repairs.size());
    }

    List<Repair> find(RepairState state) {
        return repairs.stream()
                .filter(r -> state == null || r.state() == state)
                .toList();
    }

    Optional<Repair> findById(long id) {
        return repairs.stream().filter(r -> r.id() == id).findFirst();
    }

    long open() {
        return repairs.stream()
                .filter(r -> r.state() != RepairState.COLLECTED)
                .count();
    }
}
