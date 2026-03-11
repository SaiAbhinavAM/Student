package com.example.student.controller;

import com.example.student.model.Student;
import com.example.student.service.StudentService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping("/")
    public String index(Model model) {
        return home(model);
    }

    @GetMapping("/api/students")
    public String home(Model model) {
        model.addAttribute("student", new Student());
        model.addAttribute("students", studentService.getAllStudents());
        return "index";
    }

    @PostMapping("/api/students")
    public String saveStudent(@ModelAttribute("student") Student student) {
        if (student.getName() == null || student.getName().trim().isEmpty() ||
            student.getEmail() == null || student.getEmail().trim().isEmpty() ||
            student.getCourse() == null || student.getCourse().trim().isEmpty()) {
            return "redirect:/api/students?error=All fields are required.";
        }
        try {
            studentService.saveStudent(student);
        } catch (RuntimeException e) {
            return "redirect:/api/students?error=" + e.getMessage();
        }
        return "redirect:/api/students";
    }
}
