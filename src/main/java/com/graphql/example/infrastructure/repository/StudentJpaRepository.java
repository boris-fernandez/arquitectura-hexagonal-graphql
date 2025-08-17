package com.graphql.example.infrastructure.repository;

import com.graphql.example.infrastructure.entities.StudentEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentJpaRepository extends JpaRepository<StudentEntity, Long> {
}
