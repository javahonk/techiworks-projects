package com.example.shop;

import java.util.List;

import org.hibernate.SessionFactory;

public class AddressWork {
    private final SessionFactory factory;

    public AddressWork(SessionFactory factory) {
        this.factory = factory;
    }

    public List<Address> inState(String state, int max) {
        return factory.fromTransaction(session -> session
            .createSelectionQuery("from Address where state = :state order by id", Address.class)
            .setParameter("state", state)
            .setMaxResults(max)
            .getResultList());
    }

    public boolean move(long id, String newCity) {
        return factory.fromTransaction(session -> {
            Address address = session.find(Address.class, id);
            if (address == null) return false;
            address.setCity(newCity);
            return true;
        });
    }

    public boolean delete(long id) {
        return factory.fromTransaction(session -> {
            Address address = session.find(Address.class, id);
            if (address == null) return false;
            session.remove(address);
            return true;
        });
    }
}
