package com.example.workshop.repair;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
class StatusController {

    private final RepairService service;

    StatusController(RepairService service) {
        this.service = service;
    }

    @GetMapping("/status/{code}")
    Status status(@PathVariable String code) {
        return service.status(code);
    }

    /** What a customer may see: no name, no phone, no price. */
    record Status(String bike, RepairState state) { }
}
