package com.example.sms.service;
import com.example.sms.entity.FeePayment;
import java.math.BigDecimal;
import java.util.List;

public interface FeeService {
    FeePayment processFeePayment(Long studentId, BigDecimal amount, String paymentMode, Integer semester);
    FeePayment processFeeRefund(Long paymentId, String reason);
    List<FeePayment> getStudentFeeHistory(Long studentId);
    BigDecimal getTotalFeePaid(Long studentId);
    BigDecimal getRemainingFee(Long studentId);
}
