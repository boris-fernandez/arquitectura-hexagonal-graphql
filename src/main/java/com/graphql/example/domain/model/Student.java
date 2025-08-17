package com.graphql.example.domain.model;

public record Student(
        Long id,
        String name,
        String lastName,
        Integer age,
        Course course
) {
}
