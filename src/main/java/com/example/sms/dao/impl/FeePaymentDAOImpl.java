package com.example.sms.dao.impl;
import com.example.sms.dao.FeePaymentDAO;
import com.example.sms.entity.FeePayment;
import jakarta.persistence.TypedQuery;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import java.math.BigDecimal;
import java.util.List;

@Repository
public class FeePaymentDAOImpl implements FeePaymentDAO {
    @Autowired
    private SessionFactory sessionFactory;
    
    private Session getCurrentSession() {
        return sessionFactory.getCurrentSession();
    }
    
    @Override
    public void save(FeePayment payment) {
        getCurrentSession().persist(payment);
    }
    
    @Override
    public FeePayment findById(Long id) {
        return getCurrentSession().get(FeePayment.class, id);
    }
    
    @Override
    public List<FeePayment> findByStudent(Long studentId) {
        TypedQuery<FeePayment> query = getCurrentSession().createQuery(
            "FROM FeePayment WHERE student.id = :studentId", FeePayment.class);
        query.setParameter("studentId", studentId);
        return query.getResultList();
    }
    
    @Override
    public BigDecimal getTotalPaidByStudent(Long studentId) {
        TypedQuery<BigDecimal> query = getCurrentSession().createQuery(
            "SELECT COALESCE(SUM(amount), 0) FROM FeePayment WHERE student.id = :studentId AND status = 'SUCCESS'", 
            BigDecimal.class);
        query.setParameter("studentId", studentId);
        return query.getSingleResult();
    }
    
    @Override
    public void update(FeePayment payment) {
        getCurrentSession().merge(payment);
    }
}
