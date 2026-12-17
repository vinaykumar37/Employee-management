package com.employee.service;

import com.employee.entity.*;
import com.employee.exception.ResourceNotFoundException;
import com.employee.repository.*;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;

@Service
public class AttendanceService {
    private final AttendanceRepository repo;
    private final EmployeeRepository employees;
    public AttendanceService(AttendanceRepository repo, EmployeeRepository employees) { this.repo = repo; this.employees = employees; }
    public Attendance mark(Attendance a) {
        if (a.getAttendanceDate() == null || a.getStatus() == null) throw new IllegalArgumentException("Date and status are required");
        Long id = a.getEmployee() == null ? null : a.getEmployee().getId();
        if (id == null) throw new IllegalArgumentException("Employee ID is required");
        a.setEmployee(employees.findById(id).orElseThrow(() -> new ResourceNotFoundException("Employee not found: " + id)));
        return repo.save(a);
    }
    public List<Attendance> all() { return repo.findAll(); }
    public List<Attendance> byEmployee(Long id) {
        if (!employees.existsById(id)) throw new ResourceNotFoundException("Employee not found: " + id);
        return repo.findByEmployeeId(id);
    }
    public List<Attendance> byDate(LocalDate date) { return repo.findByAttendanceDate(date); }
}
