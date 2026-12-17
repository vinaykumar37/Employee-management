package com.employee.service;

import com.employee.entity.Department;
import com.employee.exception.ResourceNotFoundException;
import com.employee.repository.DepartmentRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class DepartmentService {
    private final DepartmentRepository repo;
    public DepartmentService(DepartmentRepository repo) { this.repo = repo; }
    public Department create(Department d) { return repo.save(d); }
    public List<Department> getAll() { return repo.findAll(); }
    public Department get(Long id) { return repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Department not found: " + id)); }
    public Department update(Long id, Department input) {
        Department d = get(id); d.setName(input.getName()); d.setDescription(input.getDescription()); return repo.save(d);
    }
    public void delete(Long id) { repo.delete(get(id)); }
}
