package com.practice.arena;

import java.util.List;
import java.util.Optional;

public interface StudentService {
    List<Student> getAllStudents();
    Optional<Student> getStudentById(Long id);
    Optional<Student> getStudentByEmail(String email);
    Student addStudent(Student student);
    Student updateStudent(Long id, Student student);
    boolean deleteStudent(Long id);
}


