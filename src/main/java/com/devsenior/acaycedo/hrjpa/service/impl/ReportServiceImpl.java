package com.devsenior.acaycedo.hrjpa.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.devsenior.acaycedo.hrjpa.entity.Employee;
import com.devsenior.acaycedo.hrjpa.repository.EmployeeRepository;
import com.devsenior.acaycedo.hrjpa.service.ReportService;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class ReportServiceImpl implements ReportService{
    private final EmployeeRepository employeeRepository;
    @Override
    public List<Employee> getAllEmployees() {

        return employeeRepository.findAll();
    
    }


    @Override
    public List<Employee> getEmployeesByDepartment(String department) {
        return employeeRepository.findAllByDepartmentId(Integer.valueOf(department));
    }

    @Override
    public List<Employee> getEmployeesByCountry(String countryId) {
        return employeeRepository.findAllByCoutryId(countryId);
    }
}
