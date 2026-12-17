package com.employee.service;

import com.employee.entity.*;
import com.employee.exception.ResourceNotFoundException;
import com.employee.repository.*;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class EmployeeService {
    private final EmployeeRepository employees;
    private final DepartmentRepository departments;
    public EmployeeService(EmployeeRepository employees, DepartmentRepository departments) {
        this.employees = employees; this.departments = departments;
    }
    public Employee create(Employee e) {
        if (employees.existsByEmail(e.getEmail())) throw new IllegalArgumentException("Email already exists");
        if (e.getDepartment() != null && e.getDepartment().getId() != null)
            e.setDepartment(departments.findById(e.getDepartment().getId()).orElseThrow(() -> new ResourceNotFoundException("Department not found")));
        else e.setDepartment(null);
        return employees.save(e);
    }
    public List<Employee> getAll() { return employees.findAll(); }
    public Employee get(Long id) { return employees.findById(id).orElseThrow(() -> new ResourceNotFoundException("Employee not found: " + id)); }
    public Employee update(Long id, Employee input) {
        Employee e = get(id);
        if (!e.getEmail().equals(input.getEmail()) && employees.existsByEmail(input.getEmail()))
            throw new IllegalArgumentException("Email already exists");
        e.setName(input.getName()); e.setEmail(input.getEmail()); e.setPhone(input.getPhone());
        e.setDesignation(input.getDesignation()); e.setSalary(input.getSalary());
        if (input.getDepartment() != null && input.getDepartment().getId() != null)
            e.setDepartment(departments.findById(input.getDepartment().getId()).orElseThrow(() -> new ResourceNotFoundException("Department not found")));
        else e.setDepartment(null);
        return employees.save(e);
    }
    public void delete(Long id) { employees.delete(get(id)); }
}
