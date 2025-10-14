package com.devsenior.acaycedo.hrjpa.service;

import java.util.List;

import com.devsenior.acaycedo.hrjpa.entity.Employee;

public interface ReportService {

    List<Employee> getAllEmployees();

    List<Employee> getEmployeesByDepartment(String department);

    List<Employee> getEmployeesByCountry(String id);
    
}
