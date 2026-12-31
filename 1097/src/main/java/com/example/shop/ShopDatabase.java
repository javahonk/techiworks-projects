package com.example.shop;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public final class ShopDatabase {
    private ShopDatabase() { }

    public static SessionFactory open() {
        return new Configuration()
            .addAnnotatedClass(Address.class)
            .setProperty("jakarta.persistence.jdbc.url", required("DB_URL"))
            .setProperty("jakarta.persistence.jdbc.user", required("DB_USER"))
            .setProperty("jakarta.persistence.jdbc.password", required("DB_PASSWORD"))
            .setProperty("hibernate.hbm2ddl.auto", "validate")
            .buildSessionFactory();
    }

    static String required(String name) {
        String value = System.getenv(name);
        if (value == null || value.isBlank()) {
            throw new IllegalStateException("Setting " + name + " is missing");
        }
        return value;
    }
}
