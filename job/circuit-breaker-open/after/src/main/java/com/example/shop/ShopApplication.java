package com.example.shop;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ShopApplication {
    public static void main(String[] args) {
        try (var context = SpringApplication.run(ShopApplication.class, args)) {
            var stock = context.getBean(StockClient.class);
            for (int item : new int[] {901, 902, 903, 904, 1}) {
                try {
                    System.out.println("item " + item + ": " + stock.pieces(item) + " pieces");
                } catch (RuntimeException e) {
                    System.out.println("item " + item + ": " + e.getClass().getSimpleName()
                            + ": " + e.getMessage());
                }
            }
        }
    }
}
