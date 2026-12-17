package com.employee.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

@Entity
@Table(name = "employees")
public class Employee {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank @Column(nullable = false) 
    private String name;
    @Email @NotBlank @Column(nullable = false, unique = true) 
    private String email;
    @NotBlank private String phone;
    @NotBlank private String designation;
    @NotNull @DecimalMin("0.0") private BigDecimal salary;
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "department_id")
    private Department department;

    public Employee() {}
    public Long getId() 
    { return id; }
    public void setId(Long id)
    { this.id = id; }
    public String getName() 
    { return name; }
    public void setName(String name) 
    { this.name = name; }
    public String getEmail()
    { return email; }
    public void setEmail(String email)
    { this.email = email; }
    public String getPhone() 
    { return phone; }
    public void setPhone(String phone)
    { this.phone = phone; }
    public String getDesignation()
    { return designation; }
    public void setDesignation(String designation) 
    { this.designation = designation; }
    public BigDecimal getSalary() 
    { return salary; }
    public void setSalary(BigDecimal salary)
    { this.salary = salary; }
    public Department getDepartment() 
    { return department; }
    public void setDepartment(Department department)
    { this.department = department; }
}
