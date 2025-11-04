package com.example.sms.dao.impl;
import com.example.sms.dao.CourseDAO;
import com.example.sms.entity.Course;
import jakarta.persistence.TypedQuery;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public class CourseDAOImpl implements CourseDAO {
    @Autowired
    private SessionFactory sessionFactory;
    
    private Session getCurrentSession() {
        return sessionFactory.getCurrentSession();
    }
    
    @Override
    public void save(Course course) {
        getCurrentSession().persist(course);
    }
    
    @Override
    public Course findById(Long id) {
        return getCurrentSession().get(Course.class, id);
    }
    
    @Override
    public Course findByCourseCode(String courseCode) {
        TypedQuery<Course> query = getCurrentSession().createQuery(
            "FROM Course WHERE courseCode = :courseCode", Course.class);
        query.setParameter("courseCode", courseCode);
        List<Course> results = query.getResultList();
        return results.isEmpty() ? null : results.get(0);
    }
    
    @Override
    public List<Course> findAll() {
        return getCurrentSession().createQuery("FROM Course", Course.class).list();
    }
    
    @Override
    public void update(Course course) {
        getCurrentSession().merge(course);
    }
    
    @Override
    public void delete(Long id) {
        Course course = findById(id);
        if (course != null) getCurrentSession().remove(course);
    }
}
