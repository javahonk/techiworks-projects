package com.example.shop;

import org.springframework.boot.SpringApplication;

public class ShopApplication {
    public static void main(String[] args) {
        try (var context = SpringApplication.run(ShopApplication.class, args)) {
            System.out.println("Server answers on port "
                    + context.getEnvironment().getProperty("local.server.port"));
        }
    }
}
