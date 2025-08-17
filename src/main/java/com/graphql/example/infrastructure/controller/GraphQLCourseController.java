package com.graphql.example.infrastructure.controller;

import com.graphql.example.application.port.input.Course.CreateCourse;
import com.graphql.example.application.port.input.Course.DeleteCourse;
import com.graphql.example.application.port.input.Course.GetCourse;
import com.graphql.example.domain.model.Course;
import com.graphql.example.infrastructure.dto.course.CourseRequest;
import com.graphql.example.infrastructure.dto.course.CourseResponse;
import org.springframework.data.jpa.repository.Query;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
public class GraphQLCourseController {

    private CreateCourse createCourse;
    private DeleteCourse deleteCourse;
    private GetCourse getCourse;

    public GraphQLCourseController(CreateCourse createCourse, GetCourse getCourse, DeleteCourse deleteCourse) {
        this.createCourse = createCourse;
        this.getCourse = getCourse;
        this.deleteCourse = deleteCourse;
    }

    @QueryMapping(name = "findCourseById")
    public CourseResponse findById(@Argument String courseId){
        Course course =  getCourse.findById(Long.parseLong(courseId));
        return new CourseResponse(course.id(), course.name(), course.category(), course.teacher());
    }

    @QueryMapping(name = "findAllCourses")
    public List<CourseResponse> findAll(){
        List<Course> courseList = getCourse.findAll();
        return courseList.stream().map(course -> new CourseResponse(course.id(), course.name(), course.category(), course.teacher())).toList();
    }

    @MutationMapping(name = "createCourse")
    public CourseResponse create(@Argument(name = "inputCourse") CourseRequest courseRequest){
        Course course = createCourse.saveCourse(new Course(null, courseRequest.name(), courseRequest.category(), courseRequest.teacher()));
        return new CourseResponse(course.id(), course.name(), course.category(), course.teacher());
    }

    @MutationMapping(name = "deleteCourseById")
    public String deleteById(@Argument String courseId){
        deleteCourse.deleteById(Long.parseLong(courseId));
        return "Se elimino exitosamente el curso";
    }
}
