package com.project.leave_project.controller;

import com.project.leave_project.entity.Employee;
import com.project.leave_project.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/employee")
public class EmployeeController {

    @Autowired
    private EmployeeService service;

    @PostMapping("/add")
    public Employee addEmployee(@Valid @RequestBody Employee employee) {

        return service.addEmployee(employee);
    }
    @GetMapping("/all")
    public List<Employee> getAllEmployees() {

        return service.getAllEmployees();
    }
    @GetMapping("/{id}")
    public Employee getEmployeeById(@PathVariable Long id) {

        return service.getEmployeeById(id);
    }
    @DeleteMapping("/{id}")
    public String deleteEmployee(@PathVariable Long id) {

        return service.deleteEmployee(id);
    }
}