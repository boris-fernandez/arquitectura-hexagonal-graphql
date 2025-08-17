package com.graphql.example.application.port.input.Course;

import com.graphql.example.domain.model.Course;

import java.util.List;

public interface GetCourse {
    Course findById(Long id);
    List<Course> findAll();
}
