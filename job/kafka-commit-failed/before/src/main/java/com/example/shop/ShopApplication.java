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

    @SuppressWarnings("unchecked")
    public static void main(String[] args) throws Exception {
        Topics.fresh("jobs", 1);
        try (var context = SpringApplication.run(ShopApplication.class, args)) {
            var kafka = (KafkaTemplate<String, String>) context.getBean(KafkaTemplate.class);
            for (int i = 0; i < 10; i++) {
                kafka.send("jobs", "k" + i, "job " + i);
            }
            kafka.flush();
            work();
        }
    }

    static void work() throws InterruptedException {
        var settings = Map.<String, Object>of(
                "bootstrap.servers", "localhost:9092", "group.id", "shop",
                "auto.offset.reset", "earliest", "enable.auto.commit", false,
                "max.poll.interval.ms", 3000, "max.poll.records", MAX_POLL_RECORDS,
                "key.deserializer", StringDeserializer.class,
                "value.deserializer", StringDeserializer.class);
        int done = 0;
        try (var consumer = new KafkaConsumer<String, String>(settings)) {
            consumer.subscribe(List.of("jobs"));
            while (done < 10) {
                var jobs = consumer.poll(Duration.ofMillis(500));
                if (jobs.isEmpty()) {
                    continue;
                }
                System.out.println("got " + jobs.count() + ", first is " + jobs.iterator().next().value());
                Thread.sleep(500L * jobs.count());   // half a second of work for each job
                consumer.commitSync();
                done += jobs.count();
                System.out.println("committed, " + done + " done");
            }
        } catch (CommitFailedException e) {
            System.out.println("CommitFailedException: " + e.getMessage());
        }
    }
}
