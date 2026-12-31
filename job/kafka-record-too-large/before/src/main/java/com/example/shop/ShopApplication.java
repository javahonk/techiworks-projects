package com.example.shop;

import java.util.Map;
import java.util.concurrent.ExecutionException;
import org.springframework.kafka.KafkaException;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ShopApplication {
    public static void main(String[] args) throws Exception {
        try (var context = SpringApplication.run(ShopApplication.class, args)) {
            var limit = context.getEnvironment().getProperty("shop.topic-limit");
            Topics.fresh("orders", 1, Map.of("max.message.bytes", limit));
            var kafka = context.getBean(KafkaTemplate.class);
            var result = (SendResult<?, ?>) kafka.send("orders", "A17", "x".repeat(2_000_000)).get();
            System.out.println("sent, " + result.getRecordMetadata().serializedValueSize() + " bytes");
        } catch (KafkaException | ExecutionException e) {
            System.out.println("not sent:");
            Throwable t = e;
            while (t.getCause() != null) {
                t = t.getCause();
            }
            System.out.println(t.getClass().getSimpleName() + ": " + t.getMessage());
        }
    }
}
