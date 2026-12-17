package com.employee.controller;

import com.employee.entity.Attendance;
import com.employee.service.AttendanceService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/attendance")
public class AttendanceController {
    private final AttendanceService service;
    public AttendanceController(AttendanceService service) { this.service = service; }
    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public Attendance mark(@Valid @RequestBody Attendance a) 
    { return service.mark(a); }
    @GetMapping public List<Attendance> all()
    { return service.all(); }
    @GetMapping("/employee/{employeeId}") public List<Attendance> byEmployee(@PathVariable Long employeeId) { return service.byEmployee(employeeId); }
    @GetMapping("/date/{date}") public List<Attendance> byDate(@PathVariable @org.springframework.format.annotation.DateTimeFormat(iso = org.springframework.format.annotation.DateTimeFormat.ISO.DATE) LocalDate date) { return service.byDate(date); }
}
