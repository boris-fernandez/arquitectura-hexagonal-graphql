package com.graphql.example.infrastructure.dto.student;

import com.graphql.example.domain.model.Course;

public record StudentResponse (
        Long id,
        String name,
        String lastName,
        Integer age,
        Course course
){
}
