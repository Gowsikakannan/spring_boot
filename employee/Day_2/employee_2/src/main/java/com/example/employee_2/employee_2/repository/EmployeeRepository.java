package com.example.employee_2.employee_2.repository;

import com.example.employee_2.employee_2.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
}
