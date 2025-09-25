package com.practice.arena;

public class StudentMapper {

//    RequestDTO -> Entity
   public static Student toEntity(StudentRequestDTO dto){

       Student student = new Student();
       student.setName(dto.getName());
       student.setEmail(dto.getEmail());
       return student;


   }

//   Entity -> ResponseDTO
public static StudentResponseDTO toResponseDTo(Student student){
    StudentResponseDTO dto = new StudentResponseDTO();
    dto.setId(student.getId());
    dto.setName(student.getName());
    dto.setEmail(student.getEmail());
    return dto;
}


}
