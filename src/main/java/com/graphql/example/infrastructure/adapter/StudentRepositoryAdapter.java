package com.graphql.example.infrastructure.adapter;

import com.graphql.example.application.port.output.StudentRepositoryPort;
import com.graphql.example.domain.model.Course;
import com.graphql.example.domain.model.Student;
import com.graphql.example.infrastructure.entities.CourseEntity;
import com.graphql.example.infrastructure.entities.StudentEntity;
import com.graphql.example.infrastructure.repository.StudentJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class StudentRepositoryAdapter implements StudentRepositoryPort {

    private final StudentJpaRepository studentJpaRepository;

    @Override
    public Student saveStudent(Student student, Course course) {
        StudentEntity studentEntity = new StudentEntity(student.id(), student.name(), student.lastName(), student.age(),
                new CourseEntity(course.id(), course.name(), course.category(), course.teacher()));
        studentJpaRepository.save(studentEntity);
        return StudentEntity.toDomain(studentEntity);
    }

    @Override
    public void deleteById(Long id) {
        studentJpaRepository.deleteById(id);
    }

    @Override
    public Optional<Student> findById(Long id) {
        return studentJpaRepository.findById(id).map(StudentEntity::toDomain);
    }

    @Override
    public List<Student> findAll() {
        return studentJpaRepository.findAll().stream().map(StudentEntity::toDomain).toList();
    }
}
