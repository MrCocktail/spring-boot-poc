package com.example.oniapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.oniapi.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
        Employee findByEmail(String email);
}
