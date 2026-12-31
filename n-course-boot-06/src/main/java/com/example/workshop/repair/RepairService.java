package com.example.workshop.repair;

import com.example.workshop.ShopSettings;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.concurrent.atomic.AtomicLong;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
class RepairService {

    private static final Logger log = LoggerFactory.getLogger(RepairService.class);

    private final Map<Long, Repair> repairs = new ConcurrentSkipListMap<>();
    private final AtomicLong lastId = new AtomicLong();

    private final ShopSettings settings;

    RepairService(ShopSettings settings) {
        this.settings = settings;
    }

    synchronized Repair receive(NewRepair wanted) {
        if (open() >= settings.maxOpenRepairs()) {
            throw new WorkshopFullException(settings.maxOpenRepairs());
        }
        Repair repair = new Repair(lastId.incrementAndGet(), wanted.bike(),
                wanted.problem(), wanted.customer(), wanted.phone(),
                RepairState.RECEIVED, Instant.now());
        repairs.put(repair.id(), repair);
        log.info("Repair {} received", repair.id());
        return repair;
    }

    List<Repair> find(RepairState state) {
        return repairs.values().stream()
                .filter(r -> state == null || r.state() == state)
                .toList();
    }

    Repair get(long id) {
        Repair repair = repairs.get(id);
        if (repair == null) {
            throw new RepairNotFoundException(id);
        }
        return repair;
    }

    long open() {
        return repairs.values().stream()
                .filter(r -> r.state() != RepairState.COLLECTED)
                .count();
    }
}
