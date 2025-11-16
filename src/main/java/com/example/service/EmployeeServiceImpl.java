package com.example.service;

import com.example.model.Employee;
import com.example.repository.EmployeeRepository;
import org.springframework.core.SpringVersion;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
public class EmployeeServiceImpl implements EmployeeService{

    private final EmployeeRepository repo;

    public EmployeeServiceImpl(EmployeeRepository repo){
        this.repo = repo;
    }

    @Override
    public Employee createEmployee(Employee employee) {
        if(employee.getName() == null || employee.getName().isBlank()) {
            throw new IllegalArgumentException("Employee name cannot be null or empty");
        }
        if(employee.getSalary() == 0 || employee.getSalary()<0){
            throw new IllegalArgumentException("Salary cannot be negative or zero");
        }
        return repo.save(employee);
    }

    @Override
    public Employee getEmpById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Employee not found with id:"+id));
    }

    @Override
    public List<Employee> getAllEmployees() {
        return repo.findAll();
    }

    @Override
    public Employee updateEmployee(Long id, Employee updatedEmployee) {
        Employee existing = repo.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Employee not found for id:" +id));
        if(updatedEmployee.getName() == null || updatedEmployee.getName().isBlank()){
            throw new IllegalArgumentException("Employee cannot be null or empty");
        }
        if(updatedEmployee.getSalary() == 0 || updatedEmployee.getSalary() < 0){
            throw new IllegalArgumentException("Salary cannot be null or negative");
        }
        updatedEmployee.setName(updatedEmployee.getName());
        updatedEmployee.setDepartment(updatedEmployee.getDepartment());
        updatedEmployee.setSalary(updatedEmployee.getSalary());

        return repo.save(existing);
        }

    @Override
    public void deleteEmployee(Long id) {
        if(!repo.existsById(id)){
            throw new NoSuchElementException("Employee not found with id: " + id);
        }
        repo.deleteById(id);
    }
}
