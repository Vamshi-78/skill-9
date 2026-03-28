package com.klu.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.klu.model.Department;

public interface DepartmentRepository extends JpaRepository<Department, Long> 
{
	
}