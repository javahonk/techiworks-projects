package com.example.workshop.repair;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;
import java.net.URI;
import org.springframework.data.web.PagedModel;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/repairs")
class RepairController {

    private final RepairService service;

    RepairController(RepairService service) {
        this.service = service;
    }

    @PostMapping
    ResponseEntity<RepairView> receive(@Valid @RequestBody NewRepair wanted) {
        RepairView repair = service.receive(wanted);
        return ResponseEntity.created(URI.create("/repairs/" + repair.id())).body(repair);
    }

    @GetMapping
    PagedModel<RepairView> all(
            @RequestParam(required = false) RepairState state,
            @RequestParam(required = false) @Size(max = 80) String text,
            @RequestParam(defaultValue = "0") @Min(0) int page,
            @RequestParam(defaultValue = "20") @Min(1) @Max(100) int size) {
        return service.find(state, text, page, size);
    }

    @GetMapping("/{id}")
    RepairDetails one(@PathVariable long id) {
        return service.get(id);
    }

    @PostMapping("/{id}/lines")
    @ResponseStatus(HttpStatus.CREATED)
    RepairDetails addLine(@PathVariable long id, @Valid @RequestBody NewLine wanted) {
        return service.addLine(id, wanted);
    }

    @PutMapping("/{id}/state")
    RepairView moveTo(@PathVariable long id, @Valid @RequestBody NewState wanted) {
        return service.moveTo(id, wanted);
    }

    @GetMapping("/open-count")
    OpenCount openCount() {
        return new OpenCount(service.open());
    }

    record OpenCount(long open) { }
}
