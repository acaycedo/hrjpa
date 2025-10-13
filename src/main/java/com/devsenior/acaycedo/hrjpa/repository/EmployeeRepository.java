package com.devsenior.acaycedo.hrjpa.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.devsenior.acaycedo.hrjpa.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Integer>{

    List<Employee> findAllByDepartmentId(Integer department);
    
}
