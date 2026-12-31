package com.example.shop;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.redis.RedisConnectionFailureException;
import org.springframework.data.redis.core.StringRedisTemplate;

@SpringBootApplication
public class ShopApplication {
    public static void main(String[] args) {
        try (var context = SpringApplication.run(ShopApplication.class, args)) {
            var redis = context.getBean(StringRedisTemplate.class);
            redis.opsForValue().set("rate:EUR", "1.17");
            System.out.println("Redis answered: " + redis.opsForValue().get("rate:EUR"));
        } catch (RedisConnectionFailureException e) {
            for (Throwable t = e; t != null; t = t.getCause()) {
                System.out.println(t.getClass().getSimpleName() + ": " + t.getMessage());
            }
        }
    }
}
