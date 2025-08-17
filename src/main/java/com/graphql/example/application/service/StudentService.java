package com.graphql.example.application.service;

import com.graphql.example.application.port.input.Student.CreateStudent;
import com.graphql.example.application.port.input.Student.DeleteStudent;
import com.graphql.example.application.port.input.Student.GetStudent;
import com.graphql.example.application.port.output.CourseRepositoryPort;
import com.graphql.example.application.port.output.StudentRepositoryPort;
import com.graphql.example.domain.model.Course;
import com.graphql.example.domain.model.Student;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentService implements GetStudent, CreateStudent, DeleteStudent {

    private final StudentRepositoryPort studentRepositoryPort;
    private final CourseRepositoryPort courseRepositoryPort;

    @Override
    @Transactional(readOnly = true)
    public Student findById(Long id) {
        return studentRepositoryPort.findById(id).orElseThrow(() -> new RuntimeException("there aren't student with this id"));
    }

    @Override
    @Transactional(readOnly = true)
    public List<Student> findAll() {
        return studentRepositoryPort.findAll();
    }

    @Override
    @Transactional
    public Student saveStudent(Student student) {
        Course course = courseRepositoryPort.findById(student.course().id()).orElseThrow( () -> new RuntimeException("no existe el curso"));
        return studentRepositoryPort.saveStudent(student, course);
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        studentRepositoryPort.deleteById(id);
    }
}
