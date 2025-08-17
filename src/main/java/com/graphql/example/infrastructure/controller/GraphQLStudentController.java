package com.graphql.example.infrastructure.controller;

import com.graphql.example.application.port.input.Student.CreateStudent;
import com.graphql.example.application.port.input.Student.DeleteStudent;
import com.graphql.example.application.port.input.Student.GetStudent;
import com.graphql.example.domain.model.Student;
import com.graphql.example.infrastructure.dto.student.StudentRequest;
import com.graphql.example.infrastructure.dto.student.StudentResponse;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
public class GraphQLStudentController {

    private CreateStudent createStudent;
    private DeleteStudent deleteStudent;
    private GetStudent getStudent;

    public GraphQLStudentController(CreateStudent createStudent, DeleteStudent deleteStudent, GetStudent getStudent) {
        this.createStudent = createStudent;
        this.deleteStudent = deleteStudent;
        this.getStudent = getStudent;
    }

    @QueryMapping(name = "findStudentById")
    public StudentResponse findById(@Argument(name = "studentId") String id){
        Student student = getStudent.findById(Long.parseLong(id));
        return new StudentResponse(student.id() ,student.name(), student.lastName(), student.age(), student.course());
    }

    @QueryMapping(name = "findAllStudents")
    public List<StudentResponse> findAll(){
        List<Student> studentList = getStudent.findAll();
        return  studentList.stream()
                .map(student -> new StudentResponse(student.id() ,student.name(), student.lastName(), student.age(), student.course())).toList();
    }

    @MutationMapping
    public StudentResponse createStudent(@Argument("inputStudent") StudentRequest studentRequest){
        Student student = new Student(null, studentRequest.name(), studentRequest.lastName(), studentRequest.age(), null);
        createStudent.saveStudent(student);
        return new StudentResponse(student.id() ,student.name(), student.lastName(), student.age(), student.course());
    }

    @MutationMapping(name = "deleteStudentById")
    public String deleteById(@Argument String studentId){
        deleteStudent.deleteById(Long.parseLong(studentId));
        return "the student was successfully deleted";
    }
}
