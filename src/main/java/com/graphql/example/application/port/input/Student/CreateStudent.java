package com.graphql.example.application.port.input.Student;

import com.graphql.example.domain.model.Student;

public interface CreateStudent {
    Student saveStudent(Student student);

}
