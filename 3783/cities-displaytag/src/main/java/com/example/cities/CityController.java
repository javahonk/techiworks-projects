package com.example.cities;

import java.util.List;
import java.util.stream.IntStream;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class CityController {

    /** Example data. In a real program, this comes from the database. */
    private final List<City> cities = IntStream.rangeClosed(1, 57)
            .mapToObj(i -> new City(i, "City %02d".formatted(i), 1000 * (1 + i * 37 % 90)))
            .toList();

    @GetMapping("/cities")
    String list(Model model) {
        model.addAttribute("cities", cities);
        return "cities";
    }
}
