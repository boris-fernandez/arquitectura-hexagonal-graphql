package com.graphql.example.application.service;

import com.graphql.example.application.port.input.Course.CreateCourse;
import com.graphql.example.application.port.input.Course.DeleteCourse;
import com.graphql.example.application.port.input.Course.GetCourse;
import com.graphql.example.application.port.output.CourseRepositoryPort;
import com.graphql.example.domain.model.Course;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CourseService implements CreateCourse, DeleteCourse, GetCourse {

    private final CourseRepositoryPort courseRepositoryPort;

    @Override
    @Transactional
    public Course saveCourse(Course course) {
        return courseRepositoryPort.saveCourse(course);
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        courseRepositoryPort.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public Course findById(Long id) {
        return courseRepositoryPort.findById(id).orElseThrow(() -> new NullPointerException("there aren't course with this id"));
    }

    @Override
    @Transactional(readOnly = true)
    public List<Course> findAll() {
        return courseRepositoryPort.findAll();
    }
}
