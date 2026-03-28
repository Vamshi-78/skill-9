package com.klu.controller;

import com.klu.model.Department;
import com.klu.repository.DepartmentRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/department")
public class DepartmentController 
{

    private final DepartmentRepository repository;

    public DepartmentController(DepartmentRepository repository)
    {
        this.repository = repository;
    }

    @PostMapping
    public Department save(@RequestBody Department department)
    {

       /* if(department.getEmployees()!=null){
            department.getEmployees().forEach(emp->{
                emp.setDepartment(department);
            });
        }*/

        return repository.save(department);
    }

    @GetMapping
    public List<Department> getAll()
    {
        return repository.findAll();
    }
}