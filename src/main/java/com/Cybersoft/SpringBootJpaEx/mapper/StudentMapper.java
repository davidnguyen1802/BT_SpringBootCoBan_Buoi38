package com.Cybersoft.SpringBootJpaEx.mapper;

import com.Cybersoft.SpringBootJpaEx.dto.StudentDTO;
import com.Cybersoft.SpringBootJpaEx.entity.Student;

public class StudentMapper {
    public static StudentDTO toDTO(Student student) {

        StudentDTO studentDTO = new StudentDTO();
        studentDTO.setId(student.getId());
        studentDTO.setName(student.getName());
        studentDTO.setEmail(student.getEmail());
        studentDTO.setMajor(student.getMajor());

        return studentDTO;
    }
}
