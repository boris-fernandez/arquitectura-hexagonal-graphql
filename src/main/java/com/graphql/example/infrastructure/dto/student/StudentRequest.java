package com.graphql.example.infrastructure.dto.student;


public record StudentRequest(
        String name,
        String lastName,
        Integer age,
        String courseId
) {
}
