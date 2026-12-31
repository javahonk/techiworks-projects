package com.example.shop;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class ShopApplication {
    public static void main(String[] args) {
        try (var context = SpringApplication.run(ShopApplication.class, args)) {
            var service = context.getBean(RateService.class);
            System.out.println("first:  " + service.rate("EUR"));
            System.out.println("second: " + service.rate("EUR"));
        } catch (IllegalArgumentException e) {
            System.out.println("IllegalArgumentException: " + e.getMessage());
        }
    }
}
