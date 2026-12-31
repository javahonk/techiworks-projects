package com.example.shop;

import java.time.Duration;
import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.*;
import org.apache.kafka.clients.consumer.*;
import org.apache.kafka.common.TopicPartition;
import org.apache.kafka.common.serialization.StringDeserializer;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ShopApplication {
    static final int MAX_POLL_RECORDS = 10;
    static final long START = System.nanoTime();
    static final AtomicInteger GIVEN = new AtomicInteger();
    static final AtomicInteger TWICE = new AtomicInteger();
    static final Set<String> SEEN = ConcurrentHashMap.newKeySet();

    @SuppressWarnings("unchecked")
    public static void main(String[] args) throws Exception {
        Topics.fresh("jobs", 2);
        try (var context = SpringApplication.run(ShopApplication.class, args)) {
            var kafka = (KafkaTemplate<String, String>) context.getBean(KafkaTemplate.class);
            for (int i = 0; i < 200; i++) {
                kafka.send("jobs", "k" + i, "job " + i);
            }
            kafka.flush();
        }
        try (var pool = Executors.newFixedThreadPool(2)) {
            pool.submit(() -> work("worker-1"));
            pool.submit(() -> work("worker-2"));
        }
        System.out.println("partitions given out " + GIVEN.get() + " times, "
                + SEEN.size() + " jobs done, " + TWICE.get() + " of them twice");
    }

    static void work(String name) {
        var settings = Map.<String, Object>of(
                "bootstrap.servers", "localhost:9092", "group.id", "shop",
                "auto.offset.reset", "earliest", "client.id", name,
                "max.poll.interval.ms", 3000, "max.poll.records", MAX_POLL_RECORDS,
                "key.deserializer", StringDeserializer.class,
                "value.deserializer", StringDeserializer.class);
        long end = System.nanoTime() + 25_000_000_000L;
        try (var consumer = new KafkaConsumer<String, String>(settings)) {
            consumer.subscribe(List.of("jobs"), new ConsumerRebalanceListener() {
                public void onPartitionsRevoked(Collection<TopicPartition> p) {
                }
                public void onPartitionsAssigned(Collection<TopicPartition> p) {
                    GIVEN.incrementAndGet();
                    System.out.printf("%4.1f s  %s gets %s%n", (System.nanoTime() - START) / 1e9, name, p);
                }
                public void onPartitionsLost(Collection<TopicPartition> p) {
                    System.out.printf("%4.1f s  %s was thrown out, lost %s%n",
                            (System.nanoTime() - START) / 1e9, name, p);
                }
            });
            while (System.nanoTime() < end) {
                for (var job : consumer.poll(Duration.ofMillis(200))) {
                    Thread.sleep(400);
                    if (!SEEN.add(job.value())) {
                        TWICE.incrementAndGet();
                    }
                }
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
