package com.klu.model;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonBackReference;

@Entity
public class Employee 
{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @ManyToOne
    @JoinColumn(name = "department_id")
    @JsonBackReference
    private Department department;

    public Employee(){}

    public Long getId(){ return id; }

    public String getName(){ return name; }

    public Department getDepartment(){ return department; }

    public void setId(Long id){ this.id=id; }

    public void setName(String name){ this.name=name; }

    public void setDepartment(Department department){
        this.department=department;
    }
}