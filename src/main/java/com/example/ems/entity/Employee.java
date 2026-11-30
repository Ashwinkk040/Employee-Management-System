package com.example.ems.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "Employee")
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Empno")
    private Integer empNo; // INT in SQL, so Integer everywhere

    @Column(name = "EmpName", nullable = false, length = 100)
    private String empName;

    @Column(name = "DoJ", nullable = false)
    private LocalDate doj;

    @Enumerated(EnumType.STRING)
    @Column(name = "Gender", nullable = false, columnDefinition = "varchar(10)")
    private Gender gender;

    @Column(name = "Bsalary", nullable = false, precision = 12, scale = 2)
    private BigDecimal bsalary;

    public Employee() {
    }

    public Employee(String empName, LocalDate doj, Gender gender, BigDecimal bsalary) {
        this.empName = empName;
        this.doj = doj;
        this.gender = gender;
        this.bsalary = bsalary;
    }

    public Integer getEmpNo() { return empNo; }
    public void setEmpNo(Integer empNo) { this.empNo = empNo; }

    public String getEmpName() { return empName; }
    public void setEmpName(String empName) { this.empName = empName; }

    public LocalDate getDoj() { return doj; }
    public void setDoj(LocalDate doj) { this.doj = doj; }

    public Gender getGender() { return gender; }
    public void setGender(Gender gender) { this.gender = gender; }

    public BigDecimal getBsalary() { return bsalary; }
    public void setBsalary(BigDecimal bsalary) { this.bsalary = bsalary; }
}
