# Employee Management System (Java 17 + Spring Boot + MySQL)

## Requirements
- JDK 17
- STS / Eclipse or IntelliJ
- MySQL 8+
- Maven (STS can use its embedded Maven)

## Run in STS
1. Extract this ZIP.
2. Open STS -> File -> Import -> Maven -> Existing Maven Projects.
3. Select the extracted `EmployeeManagementSystem` folder and click Finish.
4. Open `src/main/resources/application.properties`.
5. Replace `YOUR_MYSQL_PASSWORD` with your MySQL root password.
6. Make sure MySQL is running.
7. Right-click `EmployeeApplication.java` -> Run As -> Spring Boot App.
8. Application runs at `http://localhost:9191`.

The database `employee_management` is created automatically if your MySQL user has permission. Tables are created/updated by Hibernate.

## API examples (Postman)

Base URL: `http://localhost:9191`

### Create department
POST `/api/departments`
```json
{"name":"IT","description":"Information Technology"}
```

### Create employee
POST `/api/employees`
```json
{
  "name":"Ravi Kumar",
  "email":"ravi@example.com",
  "phone":"9876543210",
  "designation":"Java Developer",
  "salary":45000,
  "department":{"id":1}
}
```

### Get all employees
GET `/api/employees`

### Get employee by ID
GET `/api/employees/1`

### Update employee
PUT `/api/employees/1`
```json
{
  "name":"Ravi Kumar",
  "email":"ravi@example.com",
  "phone":"9876543210",
  "designation":"Senior Java Developer",
  "salary":55000,
  "department":{"id":1}
}
```

### Delete employee
DELETE `/api/employees/1`

### Mark attendance
POST `/api/attendance`
```json
{
  "employee":{"id":1},
  "attendanceDate":"2026-12-15",
  "status":"PRESENT"
}
```
Allowed status: `PRESENT`, `ABSENT`, `HALF_DAY`, `LEAVE`.

### Apply for leave
POST `/api/leaves`
```json
{
  "employee":{"id":1},
  "fromDate":"2026-12-20",
  "toDate":"2026-12-22",
  "reason":"Personal work"
}
```

### Approve/reject leave
PATCH `/api/leaves/1/status`
```json
{"status":"APPROVED"}
```
Allowed status: `PENDING`, `APPROVED`, `REJECTED`.

### Attendance by employee/date
GET `/api/attendance/employee/1`
GET `/api/attendance/date/2026-12-15`

### Leaves by employee
GET `/api/leaves/employee/1`

## Notes
- All endpoints are currently open for local learning/testing. Authentication and authorization are not enabled in this starter version.
- `spring.jpa.hibernate.ddl-auto=update` is convenient for practice; use database migrations and safer schema management in production.
- For a production project, add DTOs, pagination, audit logging, automated tests, and Spring Security/JWT before deployment.
