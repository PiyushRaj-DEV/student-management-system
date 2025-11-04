package com.example.sms.service;
import com.example.sms.entity.Student;
import java.util.List;

public interface StudentService {
    Student registerStudent(Student student);
    Student getStudentById(Long id);
    List<Student> getAllStudents();
    Student updateStudent(Student student);
    void deleteStudent(Long id);
}
