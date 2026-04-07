package org.example.btthfinal.repository;

import org.example.btthfinal.model.Student;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class StudentRepository {

    private final List<Student> students = new ArrayList<>();

    public StudentRepository() {
        students.add(new Student(1L, "Nguyen Van An", "SV001", "CNTT", 2022, 3.75, "Dang hoc"));
        students.add(new Student(2L, "Tran Thi Binh", "SV002", "KTPM", 2021, 3.42, "Bao luu"));
        students.add(new Student(3L, "Le Quang Chinh", "SV003", "CNTT", 2020, 3.91, "Dang hoc"));
        students.add(new Student(4L, "Pham Minh Duc", "SV004", "HTTT", 2019, 3.10, "Tot nghiep"));
        students.add(new Student(5L, "Vo Ngoc Em", "SV005", "CNTT", 2023, 3.58, "Dang hoc"));
        students.add(new Student(6L, "Hoang Gia Huy", "SV006", "KTPM", 2022, 3.84, "Dang hoc"));
    }

    public List<Student> findAll() {
        return new ArrayList<>(students);
    }

    public Optional<Student> findById(Long id) {
        return students.stream().filter(s -> s.getId().equals(id)).findFirst();
    }
}
