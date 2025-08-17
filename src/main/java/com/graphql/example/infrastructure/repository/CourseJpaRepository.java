package com.graphql.example.infrastructure.repository;

import com.graphql.example.infrastructure.entities.CourseEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseJpaRepository extends JpaRepository<CourseEntity, Long> {
}
