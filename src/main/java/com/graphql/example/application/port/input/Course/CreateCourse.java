package com.graphql.example.application.port.input.Course;

import com.graphql.example.domain.model.Course;

public interface CreateCourse {
    Course saveCourse(Course course);
}
