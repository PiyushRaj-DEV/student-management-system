package com.example.sms;
import com.example.sms.config.AppConfig;
import com.example.sms.entity.*;
import com.example.sms.service.*;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public class MainApplication {
    public static void main(String[] args) {
        ApplicationContext ctx = new AnnotationConfigApplicationContext(AppConfig.class);
        
        StudentService studentService = ctx.getBean(StudentService.class);
        CourseService courseService = ctx.getBean(CourseService.class);
        FeeService feeService = ctx.getBean(FeeService.class);
        
        System.out.println("\n╔════════════════════════════════════════════════════╗");
        System.out.println("║     STUDENT MANAGEMENT SYSTEM - SPRING+HIBERNATE    ║");
        System.out.println("╚════════════════════════════════════════════════════╝\n");
        
        try {
            System.out.println("--- Creating Courses ---");
            Course cs = new Course();
            cs.setCourseCode("CS101");
            cs.setCourseName("Computer Science");
            cs.setDepartment("Engineering");
            cs.setDurationYears(4);
            cs.setTotalFee(new BigDecimal("400000"));
            cs.setFeePerSemester(new BigDecimal("50000"));
            courseService.createCourse(cs);
            
            Course it = new Course();
            it.setCourseCode("IT101");
            it.setCourseName("Information Technology");
            it.setDepartment("Engineering");
            it.setDurationYears(4);
            it.setTotalFee(new BigDecimal("380000"));
            it.setFeePerSemester(new BigDecimal("47500"));
            courseService.createCourse(it);
            
            System.out.println("\n--- Registering Students ---");
            Student s1 = new Student("2024CS001", "Rahul", "Sharma", "rahul@example.com");
            s1.setPhoneNumber("+91-9876543210");
            s1.setDateOfBirth(LocalDate.of(2005, 5, 15));
            s1.setAddress("Mumbai");
            s1.setGender("Male");
            s1.setCourse(cs);
            studentService.registerStudent(s1);
            
            Student s2 = new Student("2024IT001", "Priya", "Patel", "priya@example.com");
            s2.setPhoneNumber("+91-9876543211");
            s2.setDateOfBirth(LocalDate.of(2005, 8, 22));
            s2.setAddress("Ahmedabad");
            s2.setGender("Female");
            s2.setCourse(it);
            studentService.registerStudent(s2);
            
            System.out.println("\n--- Processing Fee Payments ---");
            feeService.processFeePayment(s1.getId(), new BigDecimal("50000"), "UPI", 1);
            FeePayment p2 = feeService.processFeePayment(s2.getId(), new BigDecimal("47500"), "CARD", 1);
            
            System.out.println("\n--- Fee Status Report ---");
            for (Student s : studentService.getAllStudents()) {
                BigDecimal paid = feeService.getTotalFeePaid(s.getId());
                BigDecimal remaining = feeService.getRemainingFee(s.getId());
                System.out.printf("%s - %s %s | Paid: ₹%s | Remaining: ₹%s%n",
                    s.getRollNumber(), s.getFirstName(), s.getLastName(), paid, remaining);
            }
            
            System.out.println("\n--- Processing Refund ---");
            feeService.processFeeRefund(p2.getId(), "Course withdrawal");
            
            System.out.println("\n--- All Students ---");
            studentService.getAllStudents().forEach(s -> 
                System.out.printf("%s | %s %s | %s | Status: %s%n",
                    s.getRollNumber(), s.getFirstName(), s.getLastName(),
                    s.getCourse().getCourseName(), s.getStatus()));
            
            System.out.println("\n╔════════════════════════════════════════════════════╗");
            System.out.println("║         ALL OPERATIONS COMPLETED SUCCESSFULLY!       ║");
            System.out.println("╚════════════════════════════════════════════════════╝\n");
            
            System.out.println("Key Features Demonstrated:");
            System.out.println("✓ Spring DI (Java-based config)");
            System.out.println("✓ Hibernate CRUD Operations");
            System.out.println("✓ Transaction Management");
            System.out.println("✓ Fee Payment & Refund");
            System.out.println("✓ Entity Relationships");
            
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
            e.printStackTrace();
        } finally {
            ((AnnotationConfigApplicationContext) ctx).close();
        }
    }
}
