package com.example.walks;

import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/walks")
public class WalkApi {
    record Walk(long id, String title, int minutes) { }

    @GetMapping
    List<Walk> all() {
        return List.of(new Walk(1, "Old Harbour", 90), new Walk(2, "Street Art", 60));
    }
}
