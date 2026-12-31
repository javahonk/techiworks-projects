package com.example.shop;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.example")
public class ShopApplication {
    public static void main(String[] args) throws Exception {
        Topics.fresh("orders", 1);
        try (var context = SpringApplication.run(ShopApplication.class, args)) {
            context.getBean(KafkaTemplate.class).send("orders", "A17", new Order("A17", 5)).get();
            Thread.sleep(6000);
        }
    }
}
