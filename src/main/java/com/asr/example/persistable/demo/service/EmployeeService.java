package com.asr.example.persistable.demo.service;

import com.asr.example.persistable.demo.domain.Employee;

import java.util.List;

public interface EmployeeService {
    Employee createEmployee(Employee employee);

    Employee updateEmployee(Employee employee);

    List<Employee> getAllEmployees();
}
