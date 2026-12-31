package com.example.workshop.repair;

import static com.example.workshop.repair.RepairSearch.hasState;
import static com.example.workshop.repair.RepairSearch.mentions;

import com.example.workshop.ShopSettings;
import com.example.workshop.repair.StatusController.Status;
import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;
import java.time.Instant;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PagedModel;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
class RepairService {

    private static final Logger log = LoggerFactory.getLogger(RepairService.class);

    private final RepairRepository repairs;
    private final ShopSettings settings;
    private final Counter received;

    RepairService(RepairRepository repairs, ShopSettings settings, MeterRegistry meters) {
        this.repairs = repairs;
        this.settings = settings;
        this.received = Counter.builder("workshop.repairs.received")
                .description("Bikes taken in since the start").register(meters);
    }

    @Transactional
    public RepairView receive(NewRepair wanted) {
        if (open() >= settings.maxOpenRepairs()) {
            throw new WorkshopFullException(settings.maxOpenRepairs());
        }
        Repair repair = repairs.save(new Repair(wanted, Instant.now()));
        received.increment();
        log.info("Repair {} received", repair.getId());
        return RepairView.of(repair);
    }

    @Transactional(readOnly = true)
    public PagedModel<RepairView> find(RepairState state, String text, int page, int size) {
        var newestFirst = PageRequest.of(page, size, Sort.by("receivedAt", "id").descending());
        return new PagedModel<>(repairs
                .findAll(hasState(state).and(mentions(text)), newestFirst)
                .map(RepairView::of));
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
    public Status status(String code) {
        return repairs.findByPickupCode(code)
                .map(r -> new Status(r.getBike(), r.getState()))
                .orElseThrow(RepairNotFoundException::new);
    }

    @Transactional(readOnly = true)
    public long open() {
        return repairs.countByStateNot(RepairState.COLLECTED);
    }
}
