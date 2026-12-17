package com.employee.service;

import com.employee.entity.*;
import com.employee.exception.ResourceNotFoundException;
import com.employee.repository.*;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class LeaveService {
    private final LeaveRequestRepository repo;
    private final EmployeeRepository employees;
    public LeaveService(LeaveRequestRepository repo, EmployeeRepository employees) { this.repo = repo; this.employees = employees; }
    public LeaveRequest apply(LeaveRequest l) {
        if (l.getFromDate() == null || l.getToDate() == null || l.getToDate().isBefore(l.getFromDate()))
            throw new IllegalArgumentException("Valid fromDate and toDate are required");
        Long id = l.getEmployee() == null ? null : l.getEmployee().getId();
        if (id == null) throw new IllegalArgumentException("Employee ID is required");
        l.setEmployee(employees.findById(id).orElseThrow(() -> new ResourceNotFoundException("Employee not found: " + id)));
        l.setStatus(LeaveRequest.LeaveStatus.PENDING);
        return repo.save(l);
    }
    public List<LeaveRequest> all() { return repo.findAll(); }
    public List<LeaveRequest> byEmployee(Long id) {
        if (!employees.existsById(id)) throw new ResourceNotFoundException("Employee not found: " + id);
        return repo.findByEmployeeId(id);
    }
    public LeaveRequest updateStatus(Long id, LeaveRequest.LeaveStatus status) {
        LeaveRequest l = repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Leave request not found: " + id));
        if (status == null) throw new IllegalArgumentException("Status is required");
        l.setStatus(status); return repo.save(l);
    }
}
