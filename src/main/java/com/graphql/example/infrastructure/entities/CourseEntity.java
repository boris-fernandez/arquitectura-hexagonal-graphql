package com.graphql.example.infrastructure.entities;

import com.graphql.example.domain.model.Course;
import com.graphql.example.domain.model.Student;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@Table(name = "courses")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CourseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String category;

    private String teacher;

    @OneToMany(mappedBy = "course", fetch = FetchType.LAZY, cascade = CascadeType.ALL, targetEntity = StudentEntity.class)
    private List<StudentEntity> studentList;

    public CourseEntity(Long id, String name, String category, String teacher) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.teacher = teacher;
    }

    public static Course toDomain(CourseEntity courseEntity) {
        return new Course(
                courseEntity.getId(),
                courseEntity.getName(),
                courseEntity.getCategory(),
                courseEntity.getTeacher()
        );
    }
}
