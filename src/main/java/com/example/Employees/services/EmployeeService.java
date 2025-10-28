package com.example.Employees.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.Employees.models.Employee;
import com.example.Employees.repositories.EmployeeRepository;

@Service
public class EmployeeService {

    private final EmployeeRepository repo;

    public EmployeeService(EmployeeRepository repo) {
        this.repo = repo;
    }

    public List<Employee> getAll() {
        return repo.findAll();
    }
    
}
