package com.devsenior.acaycedo.hrjpa.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.devsenior.acaycedo.hrjpa.entity.Department;

public interface DepartmentRepository extends JpaRepository<Department, Integer>{
    
}
