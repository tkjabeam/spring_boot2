package com.practice.arena;


import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
       this.studentService = studentService;

    }

    @GetMapping
    public List<StudentResponseDTO> getStudents(){
        return studentService.getAllStudents()
                .stream()
                .map(StudentMapper::toResponseDTo)
                .toList();
    }

    @PostMapping
   public ResponseEntity<StudentResponseDTO> addStudent(@RequestBody @Valid StudentRequestDTO dto) {
      try{
          Student toSave = StudentMapper.toEntity(dto);

          Student saved = studentService.addStudent(toSave);

          StudentResponseDTO response = StudentMapper.toResponseDTo(saved);

          return ResponseEntity.ok(response);
      }catch (RuntimeException e){
          return ResponseEntity.badRequest().build();
      }
    }


    @GetMapping("/{id}")
    public ResponseEntity<StudentResponseDTO> getStudentbyId(@PathVariable Long id){
       return studentService.getStudentById(id)
               .map(StudentMapper::toResponseDTo)
               .map(ResponseEntity::ok)
               .orElse(ResponseEntity.notFound().build());

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String>  deleteStudent(@PathVariable Long id) {

        boolean deleted = studentService.deleteStudent(id);

     if(deleted){
         return ResponseEntity.ok("Student deleted");
     }
     else{
     return ResponseEntity.notFound().build();
     }
    }



    @PutMapping("/{id}")
    public ResponseEntity<StudentResponseDTO> updateStudent(@PathVariable Long id, @RequestBody @Valid StudentRequestDTO dto){
       try{
           Student updated = studentService.updateStudent(id, StudentMapper.toEntity(dto));
           StudentResponseDTO response = StudentMapper.toResponseDTo(updated);
           return ResponseEntity.ok(response);

       }catch (RuntimeException e){
           return ResponseEntity.status(404).build();
       }

    }

@GetMapping("/email")
public ResponseEntity<StudentResponseDTO> findByEmail(@RequestParam String email){
        return studentService.getStudentByEmail(email)
                .map(StudentMapper::toResponseDTo)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());

}




}
