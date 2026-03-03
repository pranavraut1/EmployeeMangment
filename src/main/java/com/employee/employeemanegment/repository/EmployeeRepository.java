package com.employee.employeemanegment.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.employee.employeemanegment.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
}