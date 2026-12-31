package com.example.shop;

import java.util.concurrent.ExecutionException;
import org.springframework.kafka.KafkaException;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ShopApplication {
    public static void main(String[] args) throws Exception {
        Topics.fresh("orders", 1);
        try (var context = SpringApplication.run(ShopApplication.class, args)) {
            var kafka = context.getBean(KafkaTemplate.class);
            var result = (SendResult<?, ?>) kafka.send("orders", "A17", "created").get();
            System.out.println("sent to " + result.getRecordMetadata());
        } catch (KafkaException | ExecutionException e) {
            System.out.println("not sent:");
            for (Throwable t = e; t != null; t = t.getCause()) {
                System.out.println("  " + t.getClass().getSimpleName() + ": " + t.getMessage());
            }
        }
    }
}
