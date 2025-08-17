package com.graphql.example.application.port.output;

import com.graphql.example.domain.model.Course;

import java.util.List;
import java.util.Optional;

public interface CourseRepositoryPort {
    Course saveCourse(Course course);

    void deleteById(Long id);

    Optional<Course> findById(Long id);

    List<Course> findAll();

}
