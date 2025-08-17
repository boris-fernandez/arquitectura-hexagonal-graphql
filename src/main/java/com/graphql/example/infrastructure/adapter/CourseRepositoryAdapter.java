package com.graphql.example.infrastructure.adapter;

import com.graphql.example.application.port.output.CourseRepositoryPort;
import com.graphql.example.domain.model.Course;
import com.graphql.example.infrastructure.entities.CourseEntity;
import com.graphql.example.infrastructure.repository.CourseJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class CourseRepositoryAdapter implements CourseRepositoryPort {

    private final CourseJpaRepository courseJpaRepository;

    @Override
    public Course saveCourse(Course course) {
        CourseEntity courseEntity = new CourseEntity(course.id(), course.name(), course.category(), course.teacher());
        courseJpaRepository.save(courseEntity);
        return CourseEntity.toDomain(courseEntity);
    }

    @Override
    public void deleteById(Long id) {
        courseJpaRepository.deleteById(id);
    }

    @Override
    public Optional<Course> findById(Long id) {
        return courseJpaRepository.findById(id).map(CourseEntity::toDomain);
    }

    @Override
    public List<Course> findAll() {
        return courseJpaRepository.findAll().stream().map(CourseEntity::toDomain).toList();
    }
}
