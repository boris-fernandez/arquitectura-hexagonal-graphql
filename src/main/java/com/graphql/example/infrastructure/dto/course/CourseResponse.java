package com.graphql.example.infrastructure.dto.course;

public record CourseResponse(
        Long id,
        String name,
        String category,
        String teacher
) {
}
