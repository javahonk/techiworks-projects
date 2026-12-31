package com.example.shop;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import io.micrometer.core.instrument.MeterRegistry;
import java.io.File;

@SpringBootApplication
public class ShopApplication {
    public static void main(String[] args) {
        try (var context = SpringApplication.run(ShopApplication.class, args)) {
            var registry = context.getBean(MeterRegistry.class);
            System.out.println("Started, " + registry.getMeters().size() + " meters, "
                    + new File(MeterRegistry.class.getProtectionDomain()
                            .getCodeSource().getLocation().getPath()).getName());
        }
    }
}
