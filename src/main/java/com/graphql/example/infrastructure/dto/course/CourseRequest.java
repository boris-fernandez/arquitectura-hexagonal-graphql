package com.graphql.example.infrastructure.dto.course;

public record CourseRequest(
        String name,
        String category,
        String teacher
) {
}
