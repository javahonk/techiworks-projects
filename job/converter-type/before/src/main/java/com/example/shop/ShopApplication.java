package com.example.shop;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.core.convert.ConverterNotFoundException;

@SpringBootApplication
public class ShopApplication {
    public static void main(String[] args) {
        try (var context = SpringApplication.run(ShopApplication.class, args)) {
            var orders = context.getBean(OrdersRepository.class);
            System.out.println("empty table: " + orders.findByCity("Rome"));
            orders.save(new Orders("Rome"));
            System.out.println("one order:   " + orders.findByCity("Rome"));
        } catch (ConverterNotFoundException e) {
            System.out.println(e.getClass().getSimpleName() + ": " + e.getMessage());
        }
    }
}
