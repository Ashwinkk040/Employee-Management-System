package com.example.ems.service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.ems.dto.EmployeeDTO;
import com.example.ems.entity.Employee;
import com.example.ems.exception.ResourceNotFoundException;
import com.example.ems.repository.EmployeeRepository;

@Service
@Transactional
public class EmployeeService {

    private final EmployeeRepository repository;

    public EmployeeService(EmployeeRepository repository) {
        this.repository = repository;
    }

    public EmployeeDTO create(EmployeeDTO dto) {
        Employee employee = new Employee();
        copy(dto, employee);
        return toDto(repository.save(employee));
    }

    @Transactional(readOnly = true)
    public List<EmployeeDTO> findAll() {
        return toDtos(repository.findAll(Sort.by("empNo")));
    }

    @Transactional(readOnly = true)
    public EmployeeDTO findById(Integer empNo) {
        return toDto(getOrThrow(empNo));
    }

    public EmployeeDTO update(Integer empNo, EmployeeDTO dto) {
        Employee employee = getOrThrow(empNo);
        copy(dto, employee);
        return toDto(repository.save(employee));
    }

    public void delete(Integer empNo) {
        repository.delete(getOrThrow(empNo));
    }

    @Transactional(readOnly = true)
    public List<EmployeeDTO> findByPrefix(String letter) {
        return toDtos(repository.findByEmpNameStartingWithIgnoreCase(letter.trim()));
    }

    /** Employees who joined before (today - years). */
    @Transactional(readOnly = true)
    public List<EmployeeDTO> findByExperience(int years) {
        LocalDate cutoffDate = LocalDate.now().minusYears(years);
        return toDtos(repository.findByDojBefore(cutoffDate));
    }

    @Transactional(readOnly = true)
    public List<EmployeeDTO> findByMinSalary(BigDecimal minSalary) {
        return toDtos(repository.findByBsalaryGreaterThanEqual(minSalary));
    }

    private Employee getOrThrow(Integer empNo) {
        return repository.findById(empNo)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found with empNo " + empNo));
    }

    private void copy(EmployeeDTO dto, Employee employee) {
        employee.setEmpName(dto.empName().trim());
        employee.setDoj(dto.doj());
        employee.setGender(dto.gender());
        employee.setBsalary(dto.bsalary());
    }

    private EmployeeDTO toDto(Employee e) {
        return new EmployeeDTO(e.getEmpNo(), e.getEmpName(), e.getDoj(), e.getGender(), e.getBsalary());
    }

    private List<EmployeeDTO> toDtos(List<Employee> employees) {
        return employees.stream().map(this::toDto).toList();
    }
}
