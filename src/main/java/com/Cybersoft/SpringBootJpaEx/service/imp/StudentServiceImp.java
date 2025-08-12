package com.Cybersoft.SpringBootJpaEx.service.imp;

import com.Cybersoft.SpringBootJpaEx.dto.StudentDTO;
import com.Cybersoft.SpringBootJpaEx.entity.Student;
import com.Cybersoft.SpringBootJpaEx.mapper.StudentMapper;
import com.Cybersoft.SpringBootJpaEx.repository.StudentsRepository;
import com.Cybersoft.SpringBootJpaEx.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentServiceImp implements StudentService {
    @Autowired
    private StudentsRepository studentsRepository;

    @Override
    public List<StudentDTO> getAllStudents() {
        return studentsRepository.findAll().stream().map(StudentMapper::toDTO).toList();
    }

    @Override
    public boolean addStudent(Student student) {
        try {
            studentsRepository.save(student);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public Student updateStudent(Student student, int id) {
        return studentsRepository.findById(id)
                .map(existingStudent -> {
                    if(student.getName() != null) existingStudent.setName(student.getName());
                    if(student.getEmail() != null) existingStudent.setEmail(student.getEmail());
                    if(student.getMajor() != null) existingStudent.setMajor(student.getMajor());
                    return studentsRepository.save(existingStudent);
                })
                .orElse(null);
    }

    @Override
    public boolean deleteStudent(int id) {
        try {
            studentsRepository.deleteById(id);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
