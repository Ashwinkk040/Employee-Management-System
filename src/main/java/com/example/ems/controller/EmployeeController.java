package com.example.ems.controller;

import java.math.BigDecimal;
import java.net.URI;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.ems.dto.EmployeeDTO;
import com.example.ems.service.EmployeeService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

@RestController
@RequestMapping("/api/v1/employees")
public class EmployeeController {

    private final EmployeeService service;

    public EmployeeController(EmployeeService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<EmployeeDTO> create(@Valid @RequestBody EmployeeDTO dto) {
        EmployeeDTO created = service.create(dto);
        return ResponseEntity.created(URI.create("/api/v1/employees/" + created.empNo())).body(created); // 201
    }

    @GetMapping
    public List<EmployeeDTO> findAll() {
        return service.findAll();
    }

    @GetMapping("/{empNo}")
    public EmployeeDTO findById(@PathVariable("empNo") Integer empNo) {
        return service.findById(empNo);
    }

    @PutMapping("/{empNo}")
    public EmployeeDTO update(@PathVariable("empNo") Integer empNo, @Valid @RequestBody EmployeeDTO dto) {
        return service.update(empNo, dto);
    }

    @DeleteMapping("/{empNo}")
    public ResponseEntity<Void> delete(@PathVariable("empNo") Integer empNo) {
        service.delete(empNo);
        return ResponseEntity.noContent().build(); // 204
    }

    @GetMapping("/reports/prefix")
    public List<EmployeeDTO> byPrefix(
            @RequestParam("letter") @NotBlank(message = "letter is required") String letter) {
        return service.findByPrefix(letter);
    }

    @GetMapping("/reports/experience")
    public List<EmployeeDTO> byExperience(
            @RequestParam("years")
            @Min(value = 0, message = "years cannot be negative")
            @Max(value = 100, message = "years cannot exceed 100") int years) {
        return service.findByExperience(years);
    }

    @GetMapping("/reports/salary")
    public List<EmployeeDTO> bySalary(
            @RequestParam("minSalary")
            @DecimalMin(value = "0.0", message = "minSalary cannot be negative") BigDecimal minSalary) {
        return service.findByMinSalary(minSalary);
    }
}
