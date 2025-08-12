package com.Cybersoft.SpringBootJpaEx.controller;

import com.Cybersoft.SpringBootJpaEx.entity.Student;
import com.Cybersoft.SpringBootJpaEx.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/students")
public class StudentsController {
    @Autowired
    private StudentService studentService;

    @GetMapping("list")
    public ResponseEntity<?> getAllStudents() {
        // Giả sử bạn muốn trả về danh sách sinh viên
        return ResponseEntity.ok(studentService.getAllStudents());
    }

    @PostMapping("add")
    public ResponseEntity<?> addStudent(@RequestParam String name,
                                        @RequestParam String email,
                                        @RequestParam String major) {
        // Tạo đối tượng Student từ các tham số
       Student student = new Student();
        student.setName(name);
        student.setEmail(email);
        student.setMajor(major);

        // Gọi service để thêm sinh viên
        boolean isAdded = studentService.addStudent(student);

        if (isAdded) {
            return ResponseEntity.ok("Student added successfully");
        } else {
            return ResponseEntity.status(500).body("Failed to add student");
        }
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateStudent(@PathVariable int id,
                                           @RequestParam(required = false) String name,
                                           @RequestParam(required = false) String email,
                                           @RequestParam(required = false) String major) {

        Student student = new Student();
        student.setEmail(email);
        student.setName(name);
        student.setMajor(major);

        Student updatedStudent = studentService.updateStudent(student, id);
        if (updatedStudent != null) {
            return ResponseEntity.ok(updatedStudent);
        } else {
            return ResponseEntity.status(404).body("Student not found");
        }

    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteStudent(@PathVariable int id) {
        boolean isDeleted = studentService.deleteStudent(id);
        if (isDeleted) {
            return ResponseEntity.ok("Student deleted successfully");
        } else {
            return ResponseEntity.status(404).body("Student not found");
        }
    }
}
