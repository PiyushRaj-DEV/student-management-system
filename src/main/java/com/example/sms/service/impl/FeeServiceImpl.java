package com.example.sms.service.impl;
import com.example.sms.dao.FeePaymentDAO;
import com.example.sms.dao.StudentDAO;
import com.example.sms.entity.FeePayment;
import com.example.sms.entity.Student;
import com.example.sms.exception.StudentNotFoundException;
import com.example.sms.service.FeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@Transactional
public class FeeServiceImpl implements FeeService {
    @Autowired
    private FeePaymentDAO feePaymentDAO;
    
    @Autowired
    private StudentDAO studentDAO;
    
    @Override
    @Transactional(isolation = Isolation.READ_COMMITTED, rollbackFor = Exception.class)
    public FeePayment processFeePayment(Long studentId, BigDecimal amount, String paymentMode, Integer semester) {
        System.out.println("\n=== Processing Fee Payment ===");
        Student student = studentDAO.findById(studentId);
        if (student == null) throw new StudentNotFoundException("Student not found");
        
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
        
        FeePayment payment = new FeePayment();
        payment.setStudent(student);
        payment.setAmount(amount);
        payment.setPaymentMode(paymentMode);
        payment.setSemester(semester);
        payment.setTransactionId("TXN" + UUID.randomUUID().toString().substring(0, 8).toUpperCase());
        payment.setAcademicYear("2024-25");
        payment.setStatus("SUCCESS");
        payment.setPaymentDate(LocalDateTime.now());
        
        feePaymentDAO.save(payment);
        System.out.println("Payment successful: ₹" + amount + " | TXN: " + payment.getTransactionId());
        return payment;
    }
    
    @Override
    @Transactional(isolation = Isolation.READ_COMMITTED, rollbackFor = Exception.class)
    public FeePayment processFeeRefund(Long paymentId, String reason) {
        System.out.println("\n=== Processing Refund ===");
        FeePayment payment = feePaymentDAO.findById(paymentId);
        if (payment == null) throw new IllegalArgumentException("Payment not found");
        if (!"SUCCESS".equals(payment.getStatus())) {
            throw new IllegalStateException("Can only refund successful payments");
        }
        
        payment.setStatus("REFUNDED");
        payment.setRemarks(reason);
        feePaymentDAO.update(payment);
        System.out.println("Refund processed: ₹" + payment.getAmount());
        return payment;
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<FeePayment> getStudentFeeHistory(Long studentId) {
        return feePaymentDAO.findByStudent(studentId);
    }
    
    @Override
    @Transactional(readOnly = true)
    public BigDecimal getTotalFeePaid(Long studentId) {
        return feePaymentDAO.getTotalPaidByStudent(studentId);
    }
    
    @Override
    @Transactional(readOnly = true)
    public BigDecimal getRemainingFee(Long studentId) {
        Student student = studentDAO.findById(studentId);
        if (student == null || student.getCourse() == null) return BigDecimal.ZERO;
        BigDecimal totalFee = student.getCourse().getTotalFee();
        BigDecimal paidFee = getTotalFeePaid(studentId);
        return totalFee.subtract(paidFee);
    }
}
