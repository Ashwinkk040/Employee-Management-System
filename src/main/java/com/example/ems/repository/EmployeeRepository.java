package com.example.ems.repository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.ems.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Integer> {

    List<Employee> findByEmpNameStartingWithIgnoreCase(String prefix);

    List<Employee> findByDojBefore(LocalDate cutoffDate);

    List<Employee> findByBsalaryGreaterThanEqual(BigDecimal minSalary);
}
