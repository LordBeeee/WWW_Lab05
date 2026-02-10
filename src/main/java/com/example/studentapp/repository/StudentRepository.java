package com.example.studentapp.repository;

import com.example.studentapp.model.Student;
import org.springframework.context.annotation.Primary;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Primary
@Repository
public interface StudentRepository extends JpaRepository<Student, Integer> {
}
