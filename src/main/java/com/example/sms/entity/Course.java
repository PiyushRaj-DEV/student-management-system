package com.example.sms.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "courses")
public class Course {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(unique = true, nullable = false)
    private String courseCode;
    
    @Column(nullable = false)
    private String courseName;
    
    private String description;
    private Integer durationYears;
    
    @Column(precision = 10, scale = 2)
    private BigDecimal totalFee;
    
    @Column(precision = 10, scale = 2)
    private BigDecimal feePerSemester;
    
    private String department;
    
    @OneToMany(mappedBy = "course", cascade = CascadeType.ALL)
    private List<Student> students = new ArrayList<>();
    
    public Course() {}
    
    public Course(String courseCode, String courseName, BigDecimal totalFee) {
        this.courseCode = courseCode;
        this.courseName = courseName;
        this.totalFee = totalFee;
    }
    
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getCourseCode() { return courseCode; }
    public void setCourseCode(String courseCode) { this.courseCode = courseCode; }
    public String getCourseName() { return courseName; }
    public void setCourseName(String courseName) { this.courseName = courseName; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public Integer getDurationYears() { return durationYears; }
    public void setDurationYears(Integer durationYears) { this.durationYears = durationYears; }
    public BigDecimal getTotalFee() { return totalFee; }
    public void setTotalFee(BigDecimal totalFee) { this.totalFee = totalFee; }
    public BigDecimal getFeePerSemester() { return feePerSemester; }
    public void setFeePerSemester(BigDecimal feePerSemester) { this.feePerSemester = feePerSemester; }
    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }
    public List<Student> getStudents() { return students; }
}
