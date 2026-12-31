package com.example.cities;

/** Display Tag needs the getters, so this is a class and not a record. */
public class City {

    private final int id;
    private final String city;
    private final int people;

    public City(int id, String city, int people) {
        this.id = id;
        this.city = city;
        this.people = people;
    }

    public int getId() {
        return id;
    }

    public String getCity() {
        return city;
    }

    public int getPeople() {
        return people;
    }
}
