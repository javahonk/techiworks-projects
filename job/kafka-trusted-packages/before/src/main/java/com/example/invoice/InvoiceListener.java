package com.example.invoice;

import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.context.annotation.Bean;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.listener.DefaultErrorHandler;
import org.springframework.stereotype.Component;

@Component
public class InvoiceListener {
    @KafkaListener(topics = "orders", groupId = "invoice")
    void order(ConsumerRecord<String, Object> message) {
        System.out.println("got " + message.value().getClass().getName());
        System.out.println("    " + message.value());
    }

    /** Prints why a message could not be read. */
    @Bean
    static DefaultErrorHandler errors() {
        return new DefaultErrorHandler((message, e) -> {
            for (Throwable t = e; t != null; t = t.getCause()) {
                if (t.getCause() == null) {
                    System.out.println(t.getClass().getSimpleName() + ": " + t.getMessage());
                }
            }
        });
    }
}
