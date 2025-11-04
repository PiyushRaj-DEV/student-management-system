package com.example.sms.service.impl;
import com.example.sms.dao.StudentDAO;
import com.example.sms.entity.Student;
import com.example.sms.exception.DuplicateRecordException;
import com.example.sms.exception.StudentNotFoundException;
import com.example.sms.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional
public class StudentServiceImpl implements StudentService {
    @Autowired
    private StudentDAO studentDAO;
    
    @Override
    public Student registerStudent(Student student) {
        if (studentDAO.findByRollNumber(student.getRollNumber()) != null) {
            throw new DuplicateRecordException("Roll number exists");
        }
        if (studentDAO.findByEmail(student.getEmail()) != null) {
            throw new DuplicateRecordException("Email exists");
        }
        studentDAO.save(student);
        System.out.println("Student registered: " + student.getRollNumber());
        return student;
    }
    
    @Override
    @Transactional(readOnly = true)
    public Student getStudentById(Long id) {
        Student student = studentDAO.findById(id);
        if (student == null) throw new StudentNotFoundException("Student not found: " + id);
        return student;
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<Student> getAllStudents() {
        return studentDAO.findAll();
    }
    
    @Override
    public Student updateStudent(Student student) {
        if (studentDAO.findById(student.getId()) == null) {
            throw new StudentNotFoundException("Student not found");
        }
        studentDAO.update(student);
        return student;
    }
    
    @Override
    public void deleteStudent(Long id) {
        if (studentDAO.findById(id) == null) {
            throw new StudentNotFoundException("Student not found");
        }
        studentDAO.delete(id);
    }
}
