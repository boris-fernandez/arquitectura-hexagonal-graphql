package com.graphql.example.application.port.input.Student;

import com.graphql.example.domain.model.Student;

import java.util.List;

public interface GetStudent {
    Student findById(Long id);
    List<Student> findAll();
}
