package com.example.quanlysinhvien.controller;

import java.util.List;
import java.util.UUID;

import com.example.quanlysinhvien.entity.Student;
import com.example.quanlysinhvien.service.StudentService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping({"/students", "/"})
    public String showStudentsPage() {
        return "students";
    }

    @GetMapping("/api/students")
    @ResponseBody
    public List<Student> listStudents(@RequestParam(required = false) String keyword) {
        return studentService.search(keyword);
    }

    @GetMapping("/api/students/{id}")
    @ResponseBody
    public Student getStudent(@PathVariable UUID id) {
        return studentService.getById(id);
    }

    @PostMapping("/api/students")
    @ResponseBody
    public Student createStudent(@RequestBody Student student) {
        return studentService.save(student);
    }

    @PutMapping("/api/students/{id}")
    @ResponseBody
    public Student updateStudent(@PathVariable UUID id, @RequestBody Student student) {
        student.setId(id);
        return studentService.save(student);
    }

    @DeleteMapping("/api/students/{id}")
    @ResponseBody
    public void deleteStudent(@PathVariable UUID id) {
        studentService.delete(id);
    }
}
