package com.example.service;

import com.example.model.Employee;

import java.util.List;

public interface EmployeeService {

    Employee createEmployee(Employee employee);

    Employee getEmpById(Long id);

    List<Employee> getAllEmployees();

    Employee updateEmployee(Long id, Employee updatedEmployee);

    void deleteEmployee(Long id);

}
