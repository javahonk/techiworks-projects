package com.example.shop;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.stereotype.Component;

/** Stands for the call to another service. It is healthy, but knows only item 1. */
@Component
public class StockClient {
    @CircuitBreaker(name = "stock")
    public int pieces(int item) {
        if (item != 1) {
            throw new ItemNotFoundException("404, no item " + item);
        }
        return 7;
    }
}
