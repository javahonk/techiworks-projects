package com.example.workshop;

import java.time.LocalTime;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
class ShopController {

    private final ShopSettings settings;

    ShopController(ShopSettings settings) {
        this.settings = settings;
    }

    @GetMapping("/shop")
    Shop shop() {
        return new Shop(settings.name(), settings.opens(), settings.closes());
    }

    record Shop(String name, LocalTime opens, LocalTime closes) { }
}
