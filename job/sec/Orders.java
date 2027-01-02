package com.example.orders;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
class Orders {
    @GetMapping("/orders")
    String all() {
        return "two orders";
    }

    @GetMapping("/admin/orders")
    String admin() {
        return "all orders";
    }
}
