package com.employee.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

@Entity
@Table(name = "attendance", uniqueConstraints = @UniqueConstraint(columnNames = {"employee_id", "attendance_date"}))
public class Attendance {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private 
    Long id;
    @ManyToOne(optional = false) @JoinColumn(name = "employee_id") 
    private Employee employee;
    @NotNull @Column(name = "attendance_date", nullable = false) 
    private LocalDate attendanceDate;
    @Enumerated(EnumType.STRING) @Column(nullable = false) 
    private Status status;
    public enum Status
    { PRESENT, ABSENT, HALF_DAY, LEAVE }
    public Attendance() {}
    public Long getId() 
    { return id; }
    public void setId(Long id)
    { this.id = id; }
    public Employee getEmployee() 
    { return employee; }
    public void setEmployee(Employee employee) 
    { this.employee = employee; }
    public LocalDate getAttendanceDate() 
    { return attendanceDate; }
    public void setAttendanceDate(LocalDate attendanceDate) 
    { this.attendanceDate = attendanceDate; }
    public Status getStatus() 
    { return status; }
    public void setStatus(Status status) 
    { this.status = status; }
}
