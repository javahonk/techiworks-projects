package com.example.workshop.repair;

import com.example.workshop.ShopSettings;
import java.time.Instant;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
class RepairService {

    private static final Logger log = LoggerFactory.getLogger(RepairService.class);

    private final RepairRepository repairs;
    private final ShopSettings settings;

    RepairService(RepairRepository repairs, ShopSettings settings) {
        this.repairs = repairs;
        this.settings = settings;
    }

    @Transactional
    public RepairView receive(NewRepair wanted) {
        if (open() >= settings.maxOpenRepairs()) {
            throw new WorkshopFullException(settings.maxOpenRepairs());
        }
        Repair repair = repairs.save(new Repair(wanted, Instant.now()));
        log.info("Repair {} received", repair.getId());
        return RepairView.of(repair);
    }

    @Transactional(readOnly = true)
    public List<RepairView> find(RepairState state) {
        List<Repair> found = state == null
                ? repairs.findAllByOrderById()
                : repairs.findByStateOrderById(state);
        return found.stream().map(RepairView::of).toList();
    }

    @Transactional(readOnly = true)
    public RepairDetails get(long id) {
        return RepairDetails.of(load(id));
    }

    @Transactional
    public RepairDetails addLine(long id, NewLine wanted) {
        Repair repair = load(id);
        repair.addLine(wanted);
        return RepairDetails.of(repair);
    }

    @Transactional
    public RepairView moveTo(long id, NewState wanted) {
        Repair repair = load(id);
        repair.moveTo(wanted);
        repairs.flush();
        log.info("Repair {} is now {}", id, repair.getState());
        return RepairView.of(repair);
    }

    private Repair load(long id) {
        return repairs.findWithLinesById(id)
                .orElseThrow(() -> new RepairNotFoundException(id));
    }

    @Transactional(readOnly = true)
    public long open() {
        return repairs.countByStateNot(RepairState.COLLECTED);
    }
}
