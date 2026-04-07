package org.example.btthfinal.service;

import org.example.btthfinal.model.Student;
import org.example.btthfinal.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public List<Student> getStudents(String search, String faculty, String sortBy) {
        List<Student> filtered = studentRepository.findAll().stream()
                .filter(student -> filterBySearch(student, search))
                .filter(student -> filterByFaculty(student, faculty))
                .collect(Collectors.toList());

        if ("name".equalsIgnoreCase(sortBy)) {
            filtered.sort(Comparator.comparing(Student::getFullName, String.CASE_INSENSITIVE_ORDER));
        } else if ("gpa".equalsIgnoreCase(sortBy)) {
            filtered.sort(Comparator.comparingDouble(Student::getGpa).reversed());
        }

        return filtered;
    }

    public Student getStudentById(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Khong tim thay sinh vien voi id: " + id));
    }

    public DashboardStats getDashboardStats() {
        List<Student> students = studentRepository.findAll();
        int total = students.size();
        double averageGpa = students.stream()
                .mapToDouble(Student::getGpa)
                .average()
                .orElse(0.0);

        Student topStudent = students.stream()
                .max(Comparator.comparingDouble(Student::getGpa))
                .orElse(null);

        Map<String, Long> statusCount = students.stream()
                .collect(Collectors.groupingBy(Student::getStatus, LinkedHashMap::new, Collectors.counting()));

        Map<String, Double> percentages = new LinkedHashMap<>();
        for (Map.Entry<String, Long> entry : statusCount.entrySet()) {
            double percent = total == 0 ? 0.0 : (entry.getValue() * 100.0) / total;
            percentages.put(entry.getKey(), percent);
        }

        return new DashboardStats(total, averageGpa, topStudent, percentages);
    }

    private boolean filterBySearch(Student student, String search) {
        if (search == null || search.trim().isEmpty()) {
            return true;
        }
        return student.getFullName().toLowerCase(Locale.ROOT).contains(search.toLowerCase(Locale.ROOT));
    }

    private boolean filterByFaculty(Student student, String faculty) {
        if (faculty == null || faculty.trim().isEmpty()) {
            return true;
        }
        return student.getFaculty().equalsIgnoreCase(faculty);
    }
}
