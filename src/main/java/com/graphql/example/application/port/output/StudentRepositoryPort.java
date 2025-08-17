package com.graphql.example.application.port.output;

import com.graphql.example.domain.model.Course;
import com.graphql.example.domain.model.Student;

import java.util.List;
import java.util.Optional;

public interface StudentRepositoryPort {
    Student saveStudent(Student student, Course course);

    void deleteById(Long id);

    Optional<Student> findById(Long id);

    List<Student> findAll();
}
