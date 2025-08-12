package com.Cybersoft.SpringBootJpaEx.repository;

import com.Cybersoft.SpringBootJpaEx.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentsRepository extends JpaRepository<Student, Integer> {

}
