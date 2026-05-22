package com.project.leave_project.service;

import com.project.leave_project.entity.Employee;
import com.project.leave_project.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository repository;

    public Employee addEmployee(Employee employee) {

        return repository.save(employee);
    }
    public List<Employee> getAllEmployees() {

        return repository.findAll();
    }
    public Employee getEmployeeById(Long id) {

        return repository.findById(id).orElse(null);
    }
    public String deleteEmployee(Long id) {

        repository.deleteById(id);

        return "Employee deleted successfully";
    }
}