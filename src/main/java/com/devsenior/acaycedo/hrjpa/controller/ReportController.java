package com.devsenior.acaycedo.hrjpa.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.devsenior.acaycedo.hrjpa.entity.Employee;
import com.devsenior.acaycedo.hrjpa.service.ReportService;

import lombok.RequiredArgsConstructor;


@RequiredArgsConstructor
@RestController
@RequestMapping("/api/hrjpa/reports")
public class ReportController {
    
    private final ReportService reportService;
    
    @GetMapping("/employees")
    public List<Employee> getAllEmployees(){
        return reportService.getAllEmployees();
    }

    @GetMapping("/employees/department")
    public List<Employee> getEmployeesByDepartment(@RequestParam String department){
        return reportService.getEmployeesByDepartment(department);
    }

    @GetMapping("/employees/country")
    public List<Employee> getEmployeesByCountry(@RequestParam String id){
        return reportService.getEmployeesByCountry(id);
    }
}
