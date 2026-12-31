package com.example.walks;

import java.util.List;

import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

@Controller
public class WalkGraphql {

    // The method has the name of the field in schema.graphqls
    @QueryMapping
    List<Walk> walks() {
        return List.of(
                new Walk(1, "Old Harbour", 90, null, 1),
                new Walk(2, "Street Art", 60, null, 2));
    }
}
