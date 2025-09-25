package com.practice.arena;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;


    public StudentServiceImpl(StudentRepository studentRepository){
        this.studentRepository = studentRepository;
    }

    @Override
    public List<Student> getAllStudents(){
        return studentRepository.findAll();
    }

    @Override
    public Optional<Student> getStudentById(Long id){
        return studentRepository.findById(id);
    }

    @Override
    public Student addStudent(Student student) {
        if(studentRepository.findByEmail(student.getEmail()).isPresent()){
            throw new RuntimeException("Email already in use");
        }
        return studentRepository.save(student);
    }


    @Override
    public Optional<Student> getStudentByEmail(String email){
        return studentRepository.findByEmail(email);
    }

    @Override
    public Student updateStudent(Long id, Student updatedStudent){
        return studentRepository.findById(id)
                .map(existing -> {
                    existing.setName(updatedStudent.getName());
                    existing.setEmail(updatedStudent.getEmail());
                    return studentRepository.save(existing);
                })
                .orElseThrow(() -> new RuntimeException("Student not found"));

    }

    @Override
    public boolean deleteStudent(Long id){
        if(studentRepository.existsById(id)){
            studentRepository.deleteById(id);
            return true;
        }
        return false;
    }

}
