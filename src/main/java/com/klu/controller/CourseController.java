package com.klu.controller;

import com.klu.model.Course;
import com.klu.repository.CourseRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/course")
public class CourseController {

    private final CourseRepository repository;

    public CourseController(CourseRepository repository)
    {
        this.repository=repository;
    }

    @PostMapping
    public Course save(@RequestBody Course course)
    {
        return repository.save(course);
    }

    @GetMapping
    public List<Course> getAll()
    {
        return repository.findAll();
    }
}