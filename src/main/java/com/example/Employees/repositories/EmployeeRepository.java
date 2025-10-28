package com.example.Employees.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Employees.models.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long>{
    
}
