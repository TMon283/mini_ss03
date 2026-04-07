package org.example.btthfinal.controller;

import org.example.btthfinal.model.Student;
import org.example.btthfinal.service.DashboardStats;
import org.example.btthfinal.service.StudentService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.NoSuchElementException;

@Controller
@RequestMapping
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping("/")
    public String home() {
        return "redirect:/students";
    }

    @GetMapping("/students")
    public String studentList(
            @RequestParam(name = "search", required = false) String search,
            @RequestParam(name = "faculty", required = false) String faculty,
            @RequestParam(name = "sortBy", required = false) String sortBy,
            Model model) {
        List<Student> students = studentService.getStudents(search, faculty, sortBy);
        model.addAttribute("students", students);
        model.addAttribute("search", search);
        model.addAttribute("faculty", faculty);
        model.addAttribute("sortBy", sortBy);
        model.addAttribute("resultMessage", "Tim thay " + students.size() + " sinh vien phu hop");
        return "student-list";
    }

    @GetMapping("/students/detail")
    public String studentDetail(
            @RequestParam(name = "id") Long id,
            Model model) {
        try {
            Student student = studentService.getStudentById(id);
            model.addAttribute("student", student);
            return "student-detail";
        } catch (NoSuchElementException ex) {
            model.addAttribute("errorMessage", ex.getMessage());
            return "error";
        }
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        DashboardStats stats = studentService.getDashboardStats();
        model.addAttribute("stats", stats);
        return "dashboard";
    }
}
