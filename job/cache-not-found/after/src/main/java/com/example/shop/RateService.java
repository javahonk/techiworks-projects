package com.example.shop;

import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

@Service
public class RateService {
    int calls;

    @Cacheable("rates")
    public double rate(String currency) {
        calls++;
        System.out.println("rate(" + currency + ") was really called");
        return 1.17;
    }
}
