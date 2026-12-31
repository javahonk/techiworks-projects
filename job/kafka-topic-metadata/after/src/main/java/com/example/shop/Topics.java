package com.example.shop;

import java.util.List;
import java.util.Map;
import org.apache.kafka.clients.admin.Admin;
import org.apache.kafka.clients.admin.NewTopic;

/** Gives every run of this example an empty topic. Only for a broker on your own computer. */
public class Topics {
    public static void fresh(String name, int partitions, Map<String, String> settings)
            throws Exception {
        try (var admin = Admin.create(Map.<String, Object>of("bootstrap.servers", "localhost:9092"))) {
            if (admin.listTopics().names().get().contains(name)) {
                admin.deleteTopics(List.of(name)).all().get();
                while (admin.listTopics().names().get().contains(name)) {
                    Thread.sleep(200);
                }
                Thread.sleep(1000);
            }
            admin.createTopics(List.of(new NewTopic(name, partitions, (short) 1).configs(settings)))
                    .all().get();
            Thread.sleep(500);
        }
    }

    public static void fresh(String name, int partitions) throws Exception {
        fresh(name, partitions, Map.of());
    }
}
