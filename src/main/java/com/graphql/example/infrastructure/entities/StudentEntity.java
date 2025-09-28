package com.graphql.example.infrastructure.entities;

import com.graphql.example.domain.model.Course;
import com.graphql.example.domain.model.Student;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "students")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class StudentEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Column(name = "last_name")
    private String lastName;

    private Integer age;

    private String phone;

    @ManyToOne(fetch = FetchType.LAZY, targetEntity = CourseEntity.class)
    private CourseEntity course;

    public static Student toDomain(StudentEntity studentEntity){
        return new Student(studentEntity.getId(), studentEntity.getName(), studentEntity.getLastName(),
                studentEntity.getAge(),
                new Course(studentEntity.course.getId(), studentEntity.course.getName(), studentEntity.course.getCategory(), studentEntity.course.getTeacher()));
    }

}
