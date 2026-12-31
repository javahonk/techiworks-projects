package com.example.workshop;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
class ShopController {

    @GetMapping("/shop")
    Shop shop() {
        return new Shop("Chain & Spoke", "Bring your bike, we repair it.");
    }

    record Shop(String name, String message) { }
}
