package com.example.shop;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.jdbc.core.JdbcTemplate;

@SpringBootApplication
public class ShopApplication {
    public static void main(String[] args) {
        try (var context = SpringApplication.run(ShopApplication.class, args)) {
            var jdbc = context.getBean(JdbcTemplate.class);
            jdbc.queryForList("SELECT * FROM \"flyway_schema_history\" ORDER BY \"installed_rank\"")
                    .forEach(r -> System.out.println("version " + r.get("version") + "  "
                            + r.get("type") + "  success=" + r.get("success")));
            System.out.println("orders: " + jdbc.queryForList("SELECT * FROM orders").size() + " rows");
        } catch (RuntimeException e) {
            Throwable t = e;
            while (t.getCause() != null) {
                t = t.getCause();
            }
            System.out.println(t.getClass().getSimpleName() + ": " + t.getMessage());
        }
    }
}
