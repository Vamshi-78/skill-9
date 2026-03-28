package com.klu.controller;

import com.klu.model.Employee;
import com.klu.repository.EmployeeRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employee")
public class EmployeeController 
{

    private final EmployeeRepository repository;

    public EmployeeController(EmployeeRepository repository){
        this.repository=repository;
    }

    @PostMapping
    public Employee save(@RequestBody Employee employee)
    {
        return repository.save(employee);
    }

    @GetMapping
    public List<Employee> getAll()
    {
        return repository.findAll();
    }
}