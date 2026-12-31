package com.example.shop;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "address")
public class Address {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "street_name", nullable = false, length = 50)
    private String streetName;

    @Column(nullable = false, length = 25)
    private String city;

    @Column(nullable = false, length = 10)
    private String zip;

    @Column(nullable = false, length = 25)
    private String state;

    protected Address() { }

    public Address(String streetName, String city, String zip, String state) {
        this.streetName = streetName;
        this.city = city;
        this.zip = zip;
        this.state = state;
    }

    public Long getId() { return id; }

    public void setCity(String city) { this.city = city; }

    @Override
    public String toString() {
        return id + ": " + streetName + ", " + city + ", " + state + " " + zip;
    }
}
