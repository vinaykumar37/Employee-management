package com.employee.controller;

import com.employee.entity.LeaveRequest;
import com.employee.service.LeaveService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/leaves")
public class LeaveController {
    private final LeaveService service;
    public LeaveController(LeaveService service) { this.service = service; }
    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public LeaveRequest apply(@Valid @RequestBody LeaveRequest l) { return service.apply(l); }
    @GetMapping public List<LeaveRequest> all() { return service.all(); }
    @GetMapping("/employee/{employeeId}") public List<LeaveRequest> byEmployee(@PathVariable Long employeeId) { return service.byEmployee(employeeId); }
    @PatchMapping("/{id}/status")
    public LeaveRequest status(@PathVariable Long id, @RequestBody Map<String, String> body) {
        String value = body.get("status");
        try { return service.updateStatus(id, LeaveRequest.LeaveStatus.valueOf(value.toUpperCase())); }
        catch (Exception ex) { throw new IllegalArgumentException("Status must be PENDING, APPROVED, or REJECTED"); }
    }
}
