package com.example.sms.dao;
import com.example.sms.entity.Course;
import java.util.List;

public interface CourseDAO {
    void save(Course course);
    Course findById(Long id);
    Course findByCourseCode(String courseCode);
    List<Course> findAll();
    void update(Course course);
    void delete(Long id);
}
