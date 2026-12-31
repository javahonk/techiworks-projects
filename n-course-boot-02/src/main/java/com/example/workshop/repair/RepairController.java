package com.example.workshop.repair;

import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/repairs")
class RepairController {

    private final List<Repair> repairs = List.of(
            new Repair(1, "Red city bike", "Brake squeaks", RepairState.RECEIVED),
            new Repair(2, "Blue racing bike", "Chain jumps", RepairState.IN_WORK),
            new Repair(3, "Cargo bike", "Flat tyre", RepairState.READY));

    @GetMapping
    List<Repair> all(@RequestParam(required = false) RepairState state) {
        return repairs.stream()
                .filter(r -> state == null || r.state() == state)
                .toList();
    }

    @GetMapping("/{id}")
    ResponseEntity<Repair> one(@PathVariable long id) {
        return ResponseEntity.of(repairs.stream()
                .filter(r -> r.id() == id)
                .findFirst());
    }
}
