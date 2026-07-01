package com.abhiram.studentapi.controller;

import com.abhiram.studentapi.model.Student;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
public class StudentController {

    List<Student> students = new ArrayList<>();

    public StudentController() {
        students.add(new Student(101, "Abhiram", "CSE"));
        students.add(new Student(102, "Rahul", "ECE"));
        students.add(new Student(103, "Sai", "IT"));
    }

    @GetMapping("/students")
    public List<Student> getStudents() {
        return students;
    }
    @GetMapping("/students/{id}")
public Student getStudentById(@PathVariable int id) {

    for (Student student : students) {

        if (student.getId() == id) {
            return student;
        }

    }

    return null;
}
@DeleteMapping("/students/{id}")
public String deleteStudent(@PathVariable int id) {

    for (Student student : students) {

        if (student.getId() == id) {

            students.remove(student);

            return "Student Deleted Successfully";

        }

    }

    return "Student Not Found";

}

    @PostMapping("/students")
    public String addStudent(@RequestBody Student student) {

        students.add(student);

        return "Student Added Successfully";
    }

}