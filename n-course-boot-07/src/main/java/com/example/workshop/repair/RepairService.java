package com.example.workshop.repair;

import com.example.workshop.ShopSettings;
import java.time.Instant;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
class RepairService {

    private static final Logger log = LoggerFactory.getLogger(RepairService.class);

    private final RepairStore store;
    private final ShopSettings settings;

    RepairService(RepairStore store, ShopSettings settings) {
        this.store = store;
        this.settings = settings;
    }

    Repair receive(NewRepair wanted) {
        if (open() >= settings.maxOpenRepairs()) {
            throw new WorkshopFullException(settings.maxOpenRepairs());
        }
        long id = store.insert(wanted, Instant.now());
        log.info("Repair {} received", id);
        return get(id);
    }

    List<Repair> find(RepairState state) {
        return state == null ? store.findAll() : store.findByState(state);
    }

    Repair get(long id) {
        return store.findById(id).orElseThrow(() -> new RepairNotFoundException(id));
    }

    long open() {
        return store.countOpen();
    }
}
