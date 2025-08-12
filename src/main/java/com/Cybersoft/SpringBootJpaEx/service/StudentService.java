package com.Cybersoft.SpringBootJpaEx.service;

import com.Cybersoft.SpringBootJpaEx.dto.StudentDTO;
import com.Cybersoft.SpringBootJpaEx.entity.Student;

import java.util.List;

public interface StudentService {
    List<StudentDTO> getAllStudents();
    boolean addStudent(Student student);
    Student updateStudent(Student student, int id);
    boolean deleteStudent(int id);
}
