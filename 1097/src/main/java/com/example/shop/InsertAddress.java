package com.example.shop;

import org.hibernate.SessionFactory;

public class InsertAddress {
    public static void main(String[] args) {
        try (SessionFactory factory = ShopDatabase.open()) {
            Long id = factory.fromTransaction(session -> {
                Address address = new Address("Main St. 5", "Edison", "08817", "NJ");
                session.persist(address);
                return address.getId();
            });

            factory.inTransaction(session ->
                System.out.println(session.find(Address.class, id)));
        }
    }
}
