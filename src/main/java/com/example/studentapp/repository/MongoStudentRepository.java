package com.example.studentapp.repository;

import com.example.studentapp.model.Student;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository("mongoStudentRepository")
public class MongoStudentRepository {
    public List<Student> findAll() {
        return List.of(); // giả lập
    }

}
