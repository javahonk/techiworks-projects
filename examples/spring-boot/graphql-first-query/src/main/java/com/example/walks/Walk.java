package com.example.walks;

// note and guideId are not in the schema, so no client can see them
public record Walk(long id, String title, int minutes,
        String note, long guideId) { }
