package com.graphql.example.domain.model;

public record Course(
        Long id,
        String name,
        String category,
        String teacher
) {
}
