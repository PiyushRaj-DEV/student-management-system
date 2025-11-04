package com.example.sms.dao;
import com.example.sms.entity.Student;
import java.util.List;

public interface StudentDAO {
    void save(Student student);
    Student findById(Long id);
    Student findByRollNumber(String rollNumber);
    Student findByEmail(String email);
    List<Student> findAll();
    void update(Student student);
    void delete(Long id);
}
