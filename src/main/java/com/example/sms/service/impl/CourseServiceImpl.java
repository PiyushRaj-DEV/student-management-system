package com.example.sms.service.impl;
import com.example.sms.dao.CourseDAO;
import com.example.sms.entity.Course;
import com.example.sms.exception.DuplicateRecordException;
import com.example.sms.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional
public class CourseServiceImpl implements CourseService {
    @Autowired
    private CourseDAO courseDAO;
    
    @Override
    public Course createCourse(Course course) {
        if (courseDAO.findByCourseCode(course.getCourseCode()) != null) {
            throw new DuplicateRecordException("Course code exists");
        }
        courseDAO.save(course);
        System.out.println("Course created: " + course.getCourseCode());
        return course;
    }
    
    @Override
    @Transactional(readOnly = true)
    public Course getCourseById(Long id) {
        return courseDAO.findById(id);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<Course> getAllCourses() {
        return courseDAO.findAll();
    }
    
    @Override
    public Course updateCourse(Course course) {
        courseDAO.update(course);
        return course;
    }
}
