package com.hcl.copilotcrud.service;

import com.hcl.copilotcrud.dto.CreateEmployeeRequest;
import com.hcl.copilotcrud.dto.EmployeeResponse;
import com.hcl.copilotcrud.dto.UpdateEmployeeRequest;
import com.hcl.copilotcrud.entity.Employee;
import com.hcl.copilotcrud.exception.DuplicateEmailException;
import com.hcl.copilotcrud.exception.EmployeeNotFoundException;
import com.hcl.copilotcrud.repository.EmployeeRepository;
import org.hibernate.exception.ConstraintViolationException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public EmployeeResponse createEmployee(CreateEmployeeRequest request) {
        if (employeeRepository.existsByEmail(request.email())) {
            throw new DuplicateEmailException(request.email());
        }

        Employee employee = new Employee(
                request.name(),
                request.email(),
                request.department(),
                request.salary()
        );
        return saveAndMap(employee, request.email());
    }

    @Transactional(readOnly = true)
    public List<EmployeeResponse> getAllEmployees() {
        return employeeRepository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public EmployeeResponse getEmployeeById(Long id) {
        return toResponse(findEmployee(id));
    }

    public EmployeeResponse updateEmployee(Long id, UpdateEmployeeRequest request) {
        Employee employee = findEmployee(id);
        if (employeeRepository.existsByEmailAndIdNot(request.email(), id)) {
            throw new DuplicateEmailException(request.email());
        }

        employee.updateDetails(
                request.name(),
                request.email(),
                request.department(),
                request.salary()
        );
        return saveAndMap(employee, request.email());
    }

    public void deleteEmployee(Long id) {
        Employee employee = findEmployee(id);
        employeeRepository.delete(employee);
    }

    private Employee findEmployee(Long id) {
        return employeeRepository.findById(id)
                .orElseThrow(() -> new EmployeeNotFoundException(id));
    }

    private EmployeeResponse saveAndMap(Employee employee, String email) {
        try {
            return toResponse(employeeRepository.saveAndFlush(employee));
        } catch (DataIntegrityViolationException exception) {
            if (isEmailConstraintViolation(exception)) {
                throw new DuplicateEmailException(email);
            }
            throw exception;
        }
    }

    private boolean isEmailConstraintViolation(DataIntegrityViolationException exception) {
        Throwable cause = exception;
        while (cause != null) {
            if (cause instanceof ConstraintViolationException violation
                    && "uk_employees_email".equalsIgnoreCase(violation.getConstraintName())) {
                return true;
            }
            cause = cause.getCause();
        }
        return false;
    }

    private EmployeeResponse toResponse(Employee employee) {
        return new EmployeeResponse(
                employee.getId(),
                employee.getName(),
                employee.getEmail(),
                employee.getDepartment(),
                employee.getSalary()
        );
    }
}
