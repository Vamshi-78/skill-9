package com.klu.controller;

import com.klu.model.Student;
import com.klu.repository.StudentRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/student")
public class StudentController 
{

    private final StudentRepository repository;

    public StudentController(StudentRepository repository)
    {
        this.repository=repository;
    }

    @PostMapping
    public Student save(@RequestBody Student student)
    {
        return repository.save(student);
    }

    @GetMapping
    public List<Student> getAll()
    {
        return repository.findAll();
    }
}