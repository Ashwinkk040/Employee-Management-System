package com.example.ems.service;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.time.LocalDate;
import java.util.Optional;

import org.junit.jupiter.api.Test;

import com.example.ems.exception.ResourceNotFoundException;
import com.example.ems.repository.EmployeeRepository;

class EmployeeServiceTest {

    private final EmployeeRepository repository = mock(EmployeeRepository.class);
    private final EmployeeService service = new EmployeeService(repository);

    @Test
    void experienceReportUsesCutoffDate() {
        service.findByExperience(5);
        verify(repository).findByDojBefore(LocalDate.now().minusYears(5));
    }

    @Test
    void unknownEmployeeThrows() {
        when(repository.findById(99)).thenReturn(Optional.empty());
        assertThrows(ResourceNotFoundException.class, () -> service.findById(99));
    }
}
