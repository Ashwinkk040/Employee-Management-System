package com.example.ems.config;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.example.ems.entity.Employee;
import com.example.ems.entity.Gender;
import com.example.ems.repository.EmployeeRepository;

/** Adds sample rows when the table is empty. Turn off with app.seed-data=false. */
@Configuration
public class DataSeeder {

    @Bean
    @ConditionalOnProperty(name = "app.seed-data", havingValue = "true")
    CommandLineRunner seedEmployees(EmployeeRepository repository) {
        return args -> {
            if (repository.count() == 0) {
                repository.saveAll(List.of(
                        new Employee("Anita Rao", LocalDate.of(2018, 6, 12), Gender.FEMALE, new BigDecimal("65000")),
                        new Employee("Arjun Shetty", LocalDate.of(2022, 1, 3), Gender.MALE, new BigDecimal("42000")),
                        new Employee("Bhavana K", LocalDate.of(2015, 9, 21), Gender.FEMALE, new BigDecimal("88000")),
                        new Employee("Rahul Nair", LocalDate.of(2025, 7, 15), Gender.MALE, new BigDecimal("30000"))));
            }
        };
    }
}
