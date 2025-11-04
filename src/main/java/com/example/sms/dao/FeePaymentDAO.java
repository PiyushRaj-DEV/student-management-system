package com.example.sms.dao;
import com.example.sms.entity.FeePayment;
import java.math.BigDecimal;
import java.util.List;

public interface FeePaymentDAO {
    void save(FeePayment payment);
    FeePayment findById(Long id);
    List<FeePayment> findByStudent(Long studentId);
    BigDecimal getTotalPaidByStudent(Long studentId);
    void update(FeePayment payment);
}
