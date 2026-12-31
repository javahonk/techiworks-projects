package com.example.shop;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.jdbc.BadSqlGrammarException;
import org.springframework.jdbc.core.JdbcTemplate;

@SpringBootApplication
public class ShopApplication {
    public static void main(String[] args) {
        try (var context = SpringApplication.run(ShopApplication.class, args)) {
            var jdbc = context.getBean(JdbcTemplate.class);
            jdbc.execute("CREATE TABLE customers(id INT, city VARCHAR(20))");
            jdbc.update("INSERT INTO customers VALUES (1, 'Rome'), (2, 'Oslo')");
            System.out.println(jdbc.queryForList(
                    "SELECT * FROM customers"));
        } catch (BadSqlGrammarException e) {
            System.out.println("BadSqlGrammarException: " + e.getMessage());
            System.out.println("Caused by: " + e.getSQLException().getMessage());
        }
    }
}
