package com.example;

import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
public class PeopleController {
    public record Person(int id, String name, String city) { }

    private final Map<Integer, Person> people = new TreeMap<>(Map.of(
            1, new Person(1, "Anna", "Rome"),
            2, new Person(2, "Ben", "Oslo")));

    @GetMapping("/api/people")
    public List<Person> all() {
        return List.copyOf(people.values());
    }

    @GetMapping("/api/people/{id}")
    public Person one(@PathVariable int id) {
        Person person = people.get(id);
        if (person == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
        return person;
    }
}