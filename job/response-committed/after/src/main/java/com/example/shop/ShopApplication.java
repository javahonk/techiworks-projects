package com.example.shop;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import java.io.*;
import java.net.HttpURLConnection;
import java.net.URI;

@SpringBootApplication
public class ShopApplication {
    public static void main(String[] args) throws IOException {
        try (var context = SpringApplication.run(ShopApplication.class, args)) {
            call("/orders/7", null);
            call("/export", "abc");
        }
    }

    static void call(String path, String token) throws IOException {
        var c = (HttpURLConnection) URI.create("http://localhost:18080" + path).toURL().openConnection();
        if (token != null) {
            c.setRequestProperty("X-Token", token);
        }
        System.out.println("GET " + path + " -> status " + c.getResponseCode());
        try (var in = c.getErrorStream() != null ? c.getErrorStream() : c.getInputStream()) {
            new BufferedReader(new InputStreamReader(in)).lines()
                    .filter(x -> c.getContentType() == null || c.getContentType().startsWith("text"))
                    .forEach(x -> System.out.println("    " + x));
        } catch (IOException | UncheckedIOException e) {
            System.out.println("    connection broken: " + e.getMessage());
        }
    }
}
