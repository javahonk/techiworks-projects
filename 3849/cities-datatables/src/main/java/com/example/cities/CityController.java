package com.example.cities;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.IntStream;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CityController {

    record Page(int draw, long recordsTotal, long recordsFiltered, List<City> data) { }

    private static final Map<String, Comparator<City>> SORT = Map.of(
            "id", Comparator.comparingInt(City::id),
            "city", Comparator.comparing(City::city),
            "people", Comparator.comparingInt(City::people));

    /** Example data. In a real program, this is a table in the database. */
    private final List<City> cities = IntStream.rangeClosed(1, 57)
            .mapToObj(i -> new City(i, "City %02d".formatted(i), 1000 * (1 + i * 37 % 90)))
            .toList();

    @GetMapping("/api/cities")
    Page cities(@RequestParam int draw,
                @RequestParam int start,
                @RequestParam int length,
                @RequestParam(name = "search[value]", defaultValue = "") String search,
                @RequestParam(name = "order[0][name]", defaultValue = "id") String column,
                @RequestParam(name = "order[0][dir]", defaultValue = "asc") String dir) {
        List<City> hits = cities.stream()
                .filter(c -> c.city().toLowerCase().contains(search.toLowerCase()))
                .toList();
        Comparator<City> order = SORT.getOrDefault(column, SORT.get("id"));
        if (dir.equals("desc")) {
            order = order.reversed();
        }
        List<City> rows = hits.stream().sorted(order)
                .skip(Math.max(start, 0))
                .limit(Math.clamp(length, 1, 100))
                .toList();
        return new Page(draw, cities.size(), hits.size(), rows);
    }
}
