package com.employee.controller;

import com.employee.entity.Department;
import com.employee.service.DepartmentService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/departments")
public class DepartmentController {
    private final DepartmentService service;
    public DepartmentController(DepartmentService service) { this.service = service; }
    @PostMapping public Department create(@Valid @RequestBody Department d) { return service.create(d); }
    @GetMapping public List<Department> all() { return service.getAll(); }
    @GetMapping("/{id}") public Department get(@PathVariable Long id) { return service.get(id); }
    @PutMapping("/{id}") public Department update(@PathVariable Long id, @Valid @RequestBody Department d) { return service.update(id, d); }
    @DeleteMapping("/{id}") public void delete(@PathVariable Long id) { service.delete(id); }
}
